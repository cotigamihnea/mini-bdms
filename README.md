# Implementare Mini-Sistem de Gestiune a Bazelor de Date (SGBD)

## Funcționalități

1. **Gestionarea Bazei de Date (Database)**:
   - Organizează datele în memorie sub formă de tabele, menținând imutabilitatea.
   - Permite inserarea, actualizarea, ștergerea și căutarea tabelelor în baza de date.

2. **Operațiuni pe Tabele (Table)**:
   - Suportă operațiuni relaționale clasice: proiecție (selecție de coloane), filtrare, actualizare, sortare și produs cartezian.
   - Parsează și instanțiază rapid tabele direct din șiruri de caractere formatate CSV.

3. **Sistem de Filtrare și Condiții Logice (FilterCond)**:
   - Implementează un Arbore Sintactic Abstract (AST) pentru a evalua condiții de filtrare complexe pe rânduri.
   - Suportă operatori logici standard (AND, OR, NOT) și cuantificatori (ANY, ALL).

4. **Interogări Complexe (Queries)**:
   - Simulează interogări SQL avansate (echivalente cu SELECT, WHERE, ORDER BY) prin combinarea operațiunilor relaționale cu filtrele logice.

---

### 1. **Gestionarea Bazei de Date (Database)**
- **`insert` / `update` / `delete`**: Modifică schema bazei de date adăugând, suprascriind sau eliminând tabele pe baza numelui. Respectând paradigma funcțională (imutabilitatea), fiecare operație returnează o nouă instanță a clasei `Database` cu lista de tabele actualizată.
- **`selectTables`**: Filtrează și extrage un subset specific de tabele pe baza unei liste de nume, returnând un obiect `Option[Database]` (gestionând astfel elegant cazul în care nicio tabelă nu este găsită).
- **`getTable`**: Caută și returnează o tabelă după numele ei. Este o funcție esențială pentru a iniția lanțurile de interogări (queries).

### 2. **Operațiuni pe Tabele (Table)**
- **`insert` / `delete`**: Permite adăugarea sau eliminarea unui rând (`Row` - un alias pentru `Map[String, String]`) din tabelă. La inserare, verifică existența rândului pentru a evita duplicatele.
- **`sort`**: Ordonează rândurile tabelei pe baza valorilor dintr-o coloană specificată, cu opțiunea de a alege ordinea ascendentă sau descendentă.
- **`select`**: Realizează operația de proiecție (echivalentul clauzei `SELECT` din SQL). Din fiecare rând păstrează doar coloanele specificate ca argument, eliminând restul.
- **`cartesianProduct`**: Combină fiecare rând din tabela curentă cu fiecare rând dintr-o altă tabelă. Pentru a evita coliziunile, cheile rezultate sunt prefixate cu numele tabelelor de proveniență (ex: `NumeTabela.NumeColoana`).
- **`filter` / `update`**: Păstrează sau modifică rândurile pe baza unei condiții `FilterCond`. Funcția `update` aplică un dicționar de schimbări strict pe rândurile care satisfac condiția respectivă.
- **`fromCSV` și `apply`**: Funcții din *companion object* care parsează un string în format CSV și construiesc instanța de `Table`, extrăgând automat header-ele de pe prima linie și asociindu-le cu valorile corespunzătoare.

### 3. **Sistem de Filtrare și Condiții Logice (FilterCond)**
- **`Field`**: Condiția de bază a sistemului. Aplică un predicat (o funcție lambda `String => Boolean`) pe o anumită coloană a unui rând. Returnează `Option[Boolean]` pentru a trata sigur cazurile în care coloana cerută nu există (întorcând `None`).
- **`Compound` / `And` / `Or` / `Equal`**: Operatori care combină două condiții. Evaluează ambele condiții și aplică funcția logică corespunzătoare, ținând cont de cazurile invalide (`None`).
- **`Not`**: Inversează rezultatul evaluării unei condiții.
- **`Any` / `All`**: Cuantificatori care evaluează o listă de condiții. `Any` returnează `true` dacă cel puțin o condiție este validată, în timp ce `All` necesită ca toate condițiile să fie îndeplinite fără a conține rezultate false sau invalide.

### 4. **Interogări Complexe (Queries)**
- **`query_1` / `query_2` / `query_3`**: Funcții care demonstrează capabilitățile sistemului, replicând comportamentul interogărilor din bazele de date reale. Ele funcționează prin "chaining" (înlănțuire): extrag tabela dorită, aplică un filtru complex format din noduri logice (ex: `And`, `Field`, `Any`), proiectează doar anumite coloane (`select`) și, în final, sortează rezultatele (`sort`). Totul se întâmplă într-un context de siguranță folosind monada `Option`.