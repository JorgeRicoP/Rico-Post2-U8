# Sistema de Inventario empleando CQRS

---
## Descripción del Proyecto

Este proyecto implementa un sistema de gestión de inventario aplicando el patrón arquitectónico CQRS (Command Query Responsibility Segregation).

El objetivo es separar completamente las operaciones de:

* Escritura (Commands) → modifican el estado
* Lectura (Queries) → consultan datos optimizados

Esto permite mejorar la escalabilidad, mantenibilidad y claridad del sistema.

---

# Arquitectura Implementada (CQRS)

El sistema se divide en dos grandes flujos:

## Command Side (Escritura)

Encargado de modificar el estado del sistema.

* AgregarProductoCommand
* ActualizarStockCommand
* EliminarProductoCommand
* AgregarProductoHandler
* ActualizarStockHandler
* EliminarProductoHandler
* ProductoWriteRepository

---

## Query Side (Lectura)

Encargado únicamente de consultar información.

* BuscarProductoQuery
* ListarProductosQuery
* BuscarProductoQueryHandler
* ListarProductosQueryHandler
* ProductoReadRepository
* ProductoView

---

# Tecnologias utilizadas

+ Java 17
+ Spring Boot 3
+ Spring Web
+ Spring Data JPA
+ H2 Database
+ Maven

---

# Instrucciones de Ejecución

## Pasos

1. Clonar el repositorio

git clone https://github.com/JorgeRicoP/Rico-Post2-U8.git 
cd rico-post2-u8

2. Compilar el proyecto

   mvn clean compile

3. Ejecutar la aplicación

   mvn spring-boot:run

4. Verificar ejecución

La aplicación estará disponible en:

http://localhost:8080
---

## Endpoints del Sistema

### Crear producto

```
POST /api/inventario/productos
```

![POST201CrearProducto.jpg](captures/POST201CrearProducto.jpg)

### Actualizar stock

```
PATCH /api/inventario/productos/{id}/stock
```
#### Aumento:
![PATCH200OKStock.jpg](captures/PATCH200OKStock.jpg)

#### Reducción:
![PATCH200OKStockR.jpg](captures/PATCH200OKStockR.jpg)

### Eliminar producto

```
DELETE /api/inventario/productos/{id}
```

### Listar productos

```
GET /api/inventario/productos
```

![GET200OKListarProductos.jpg](captures/GET200OKListarProductos.jpg)

### Buscar producto por ID

```
GET /api/inventario/productos/{id}
```

![GET200OKBuscarPorID.jpg](captures/GET200OKBuscarPorID.jpg)

---

## Validaciones Implementadas

+ Nombre obligatorio
![POST400BadRequestNomVacio.jpg](captures/POST400BadRequestNomVacio.jpg)

+ Precio mayor a 0
![POST400BadRequestPrecioInv.jpg](captures/POST400BadRequestPrecioInv.jpg)

+ Stock no puede ser negativo
![PATCH400BadRequestStock.jpg](captures/PATCH400BadRequestStock.jpg)

---
