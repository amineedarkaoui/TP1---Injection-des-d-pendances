# TP1 - Injection des dépendances

## Informations du projet
- **Auteur:**
- **Date:**
- **Cours:**

---

## Partie 1 : Injection des dépendances

### 1. Création de l'interface IDao avec une méthode getData

```java
public interface IDao {
	double getData();
}
```

---

### 2. Création d'une implémentation de l'interface IDao

```java
public class DaoImpl implements IDao {
    @Override
    public double getData() {
        System.out.println("Getting data from Database");
        double data = 15.13;
        return data;
    }
}
```

---

### 3. Création de l'interface IMetier avec une méthode calcul

```java
public interface IMetier {
    double calcul();
    void setDao(IDao dao);
}
```

---

### 4. Création d'une implémentation de l'interface IMetier en utilisant le couplage faible


```java
public class MetierImpl implements IMetier {
    private IDao dao;

    @Override
    public double calcul() {
        System.out.println("Calcul de donnees...");
        return dao.getData() * 3;
    }
}
```

---

### 5. Injection des dépendances

#### a. Par instanciation statique

```java
public class MetierImplStat implements IMetier {
    private IDao dao = new DaoImpl();

    @Override
    public double calcul() {
        System.out.println("Calcul de donnees...");
        return dao.getData() * 3;
    }

    @Override
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
```

**Résultat:**


**Avantages:**


**Inconvénients:**


---

#### b. Par instanciation dynamique

**Description:**


```java
public class MetierImplDyn implements IMetier {
    private IDao dao;

    public MetierImplDyn(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        System.out.println("Calcul de donnees...");
        return dao.getData() * 3;
    }

    @Override
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
```

**Résultat:**


**Avantages:**


**Inconvénients:**


---

#### c. En utilisant le Framework Spring

##### Version XML

**Description:**


**Fichier de configuration XML:**
```xml

```

**Code Java:**
```java

```

**Résultat:**


**Avantages:**


**Inconvénients:**


---

##### Version Annotations

**Description:**


**Code Java:**
```java

```

**Résultat:**


**Avantages:**


**Inconvénients:**


---

## Partie 2 : Mini Projet - Framework Injection des dépendances

### Objectif du Framework

**Description:**


---

### Architecture du Framework

**Diagramme de classes:**


**Description des composants:**


---

### 1. Injection via fichier XML avec JAX Binding (OXM)

**Description:**


**Fichier de configuration XML:**
```xml

```

**Classes du Framework:**
```java

```

**Exemple d'utilisation:**
```java

```

**Explication du fonctionnement:**


---

### 2. Injection via Annotations

**Description:**


**Annotations personnalisées créées:**
```java

```

**Classes du Framework:**
```java

```

**Exemple d'utilisation:**
```java

```

**Explication du fonctionnement:**


---

### 3. Types d'injection supportés

#### a. Injection via le Constructeur

**Description:**


```java

```

**Exemple:**


---

#### b. Injection via le Setter

**Description:**


```java

```

**Exemple:**


---

#### c. Injection via Attribut (Field)

**Description:**


```java

```

**Exemple:**


---

## Tests et Démonstrations

### Tests unitaires

**Description:**


```java

```

**Résultats:**


---

### Démonstration complète

**Scénario:**


```java

```

**Résultat:**


---

## Comparaison des approches

### Tableau comparatif

| Approche | Avantages | Inconvénients | Cas d'usage |
|----------|-----------|---------------|-------------|
| Instanciation statique | | | |
| Instanciation dynamique | | | |
| Spring XML | | | |
| Spring Annotations | | | |
| Framework personnalisé XML | | | |
| Framework personnalisé Annotations | | | |

---

## Difficultés rencontrées et solutions

**Difficulté 1:**


**Solution:**


**Difficulté 2:**


**Solution:**


---

## Améliorations possibles

1.

2.

3.

---

## Conclusion

**Apprentissages:**


**Réflexion personnelle:**


---

## Références

1.

2.

3.

---

## Annexes

### Structure du projet

```
tp1/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── ma/
│   │           └── amine/
│   │               └── tp1/
│   │                   ├── App.java
│   │                   ├── dao/
│   │                   │   ├── IDao.java
│   │                   │   ├── DaoImpl.java
│   │                   │   └── DaoImplV2.java
│   │                   └── metier/
│   │                       ├── IMetier.java
│   │                       └── MetierImpl.java
│   └── test/
│       └── java/
│           └── ma/
│               └── amine/
│                   └── tp1/
│                       └── AppTest.java
└── README.md
```

### Commandes Maven utilisées

```bash
# Compilation


# Exécution


# Tests

```
