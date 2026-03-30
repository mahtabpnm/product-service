# 🔧 Lombok Debug Guide for `Product.java`

## The Problem

All imports (`lombok.*`, `org.springframework.*`) showed as **red / "Cannot resolve symbol"** in IntelliJ IDEA, even though `pom.xml` had Lombok configured correctly and `.\mvnw.cmd clean compile` succeeded.

---

## Root Cause

There were **two issues**:

### 1. Missing Semicolon on Import (Code Bug)

```java
// ❌ BEFORE — missing semicolon cascaded errors to every line below
import lombok.Builder

// ✅ AFTER
import lombok.Builder;
```

### 2. Broken IntelliJ Project Files (The Real Problem)

The `.idea/modules.xml` pointed to **two wrong `.iml` files**:

```xml
<!-- ❌ BEFORE — these were plain Java modules with NO library dependencies -->
<module filepath="$PROJECT_DIR$/src/main/main.iml" />
<module filepath="$PROJECT_DIR$/src/test/test.iml" />
```

Those `.iml` files only had:
```xml
<orderEntry type="inheritedJdk" />
<orderEntry type="sourceFolder" forTests="false" />
<!-- No Lombok, no Spring, no MongoDB — nothing! -->
```

This meant IntelliJ had **zero knowledge** of any Maven dependency. Every import was red.

---

## What Was Fixed

### Step 1: Fixed `Product.java` to use Lombok properly

```java
package com.programmingmahtab.product_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(value = "product")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
}
```

### Step 2: Regenerated IntelliJ project files from Maven

```powershell
# Deleted the broken .iml files and .idea directory
Remove-Item src\main\main.iml
Remove-Item src\test\test.iml
Remove-Item .idea -Recurse

# Generated correct IntelliJ files from pom.xml via Maven
.\mvnw.cmd idea:idea
```

This created `product-service.iml` at the project root with **all 573 lines** of library references (Lombok, Spring Boot, MongoDB, etc.) pulled from Maven.

### Step 3: Created proper `.idea` config files

- **`modules.xml`** → now points to `product-service.iml` (the Maven-generated one)
- **`compiler.xml`** → annotation processing **enabled** with Lombok JAR path
- **`misc.xml`** → Maven project manager configured, Java 17 SDK

---

## How Lombok Connects to `mvnw`

Your `pom.xml` configures Lombok in three places:

| Config | Purpose |
|--------|---------|
| `<dependency>` for `lombok` | Downloads Lombok JAR via Maven |
| `<annotationProcessorPaths>` in `maven-compiler-plugin` | Tells `javac` to run Lombok at compile time |
| `<exclude>` in `spring-boot-maven-plugin` | Excludes Lombok from final `.jar` (compile-time only) |

When you run `.\mvnw.cmd clean compile`, Maven uses these configs to generate getters, setters, builders, constructors, `toString`, `equals`, and `hashCode` at compile time.

---

## What Each Lombok Annotation Generates

| Annotation | Generates |
|---|---|
| `@Data` | `@Getter` + `@Setter` + `@ToString` + `@EqualsAndHashCode` + `@RequiredArgsConstructor` |
| `@Builder` | Builder pattern: `Product.builder().name("X").price(...).build()` |
| `@AllArgsConstructor` | Constructor with all fields |
| `@NoArgsConstructor` | Empty no-arg constructor |

---

## If Red Lines Still Appear After Reopening

You must **close IntelliJ completely and reopen the project**:

1. **File → Close Project**
2. **File → Open** → select `C:\Users\mahta\Desktop\product-service\pom.xml`
3. When prompted, choose **"Open as Project"**
4. Wait for IntelliJ to index (progress bar at bottom)

Then verify:
- **Settings → Build → Compiler → Annotation Processors** → ✅ "Enable annotation processing"
- **Settings → Plugins** → "Lombok" plugin is installed and enabled
