# TP1 - Injection des dépendances

## Informations du projet
- **Auteur:** Amine Edarkaoui
- **Date:** Mars 2026
- **Cours:** Architecture JEE et Middlewate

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

    @Override
    public void setDao(IDao dao) {
        this.dao = dao;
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
Calcul de donnees...
Getting data from Database
45.39


**Avantages:**
- Implementation simple et rapide.
- Pas besoin de configuration externe.


**Inconvénients:**
- Couplage fort avec `DaoImpl`.
- Difficile de remplacer la source de donnees pour les tests ou l'evolution.


---

#### b. Par instanciation dynamique

**Description:**
Le composant metier recoit son DAO de l'exterieur (constructeur ou setter), ce qui reduit le couplage et facilite le changement d'implementation.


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
Exemple avec `DaoImpl`:
Calcul de donnees...
Getting data from Database
45.39


**Avantages:**
- Couplage faible (dependance injectee).
- Meilleure testabilite.
- Plus flexible pour changer d'implementation DAO.


**Inconvénients:**
- Il faut un mecanisme externe pour creer et injecter les dependances.
- Gestion manuelle plus verbeuse sans framework.


---

#### c. En utilisant le Framework Spring

##### Version XML

**Fichier de configuration XML:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd">
    <bean id="d" class="ma.amine.tp1.dao.DaoImplV2"></bean>
    <bean id="metier" class="ma.amine.tp1.metier.MetierImplDyn">
        <constructor-arg name="dao" ref="d"></constructor-arg>
    </bean>
</beans>
```

**Code Java:**
```java
public class PresSpringXML {
    public static void main(String[] args) {
        ApplicationContext springContext = new ClassPathXmlApplicationContext("config.xml");

        IMetier metier = (IMetier) springContext.getBean("metier");
        System.out.println(metier.calcul());
    }
}
```

**Résultat:**\
Calcul de donnees...\
Getting data from Detector\
0.33

**Avantages:**
- Configuration externe et centralisee des dependances.
- Changement d'implementation sans modifier le code Java metier.
- Bonne separation entre configuration et logique metier.


**Inconvénients:**
- Fichier XML supplementaire a maintenir.
- Risque d'erreurs de configuration detectees a l'execution.


---

##### Version Annotations

**Description:**
Les composants sont detectes automatiquement par scan du package, et les dependances sont injectees via annotations (`@Component`, `@Autowired`, `@Qualifier`).


**Code Presentation:**
```java
public class PresSpringAnn {
    public static void main(String[] args) {
        ApplicationContext springContext = new AnnotationConfigApplicationContext("ma.amine.tp1");

        IMetier metier = springContext.getBean(IMetier.class);
        System.out.println(metier.calcul());
    }
}
```

**Code Metier:**
```java
@Component("m")
public class MetierImplDyn implements IMetier {
    @Autowired
    @Qualifier("d")
    private IDao dao;

    public MetierImplDyn(IDao dao) {
        this.dao = dao;
    }

    public MetierImplDyn() {}
    ...
```

**Code DAO:**
```java
@Component("d")
public class DaoImpl implements IDao {
    @Override
    public double getData() {
        System.out.println("Getting data from Database");
        double data = 15.13;
        return data;
    }
}
```

**Résultat:**
Calcul de donnees...
Getting data from Database
45.39


**Avantages:**
- Moins de configuration XML.
- Code plus moderne et lisible avec les annotations Spring.
- Integration naturelle avec l'ecosysteme Spring.


**Inconvénients:**
- Couplage au framework via annotations.
- Le comportement d'injection est moins explicite qu'une configuration XML centralisee.


---



## Conclusion

**Apprentissages:**
- Difference entre couplage fort (instanciation directe) et couplage faible (injection).
- Interet de l'IoC pour separer creation des objets et logique metier.
- Deux approches Spring pour l'injection: XML et annotations.


**Réflexion personnelle:**
L'approche par annotations est la plus pratique pour un projet moderne, mais comprendre l'XML reste utile pour lire/maintenir des applications existantes et bien assimiler le principe d'injection des dependances.


---

## Références

1.
    Cours et supports du module Spring (TP Injection des dependances).

2.
    Documentation Spring Framework: https://docs.spring.io/spring-framework/reference/

3.
    Documentation Maven: https://maven.apache.org/guides/

---

## Annexes

### Structure du projet

```
tp1/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ma/
│   │   │       └── amine/
│   │   │           └── tp1/
│   │   │               ├── dao/
│   │   │               │   ├── IDao.java
│   │   │               │   ├── DaoImpl.java
│   │   │               │   └── DaoImplV2.java
│   │   │               ├── metier/
│   │   │               │   ├── IMetier.java
│   │   │               │   ├── MetierImplStat.java
│   │   │               │   └── MetierImplDyn.java
│   │   │               └── pres/
│   │   │                   ├── PresStat.java
│   │   │                   ├── PresSpringXML.java
│   │   │                   └── PresSpringAnn.java
│   │   └── resources/
│   │       └── config.xml
│   └── test/
│       └── java/
│           └── ma/
│               └── amine/
│                   └── tp1/
│                       └── AppTest.java
```

### Commandes Maven utilisées

```bash
# Compilation
mvn clean compile


# Exécution
mvn -Dexec.mainClass="ma.amine.tp1.pres.PresStat" org.codehaus.mojo:exec-maven-plugin:3.5.0:java
mvn -Dexec.mainClass="ma.amine.tp1.pres.PresSpringXML" org.codehaus.mojo:exec-maven-plugin:3.5.0:java
mvn -Dexec.mainClass="ma.amine.tp1.pres.PresSpringAnn" org.codehaus.mojo:exec-maven-plugin:3.5.0:java


# Tests
mvn test

```
