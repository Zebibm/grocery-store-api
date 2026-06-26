# Grocery Store API

## Project Overview
A full-featured e-commerce REST API built with Spring Boot for a grocery store. This project demonstrates backend development skills including authentication, CRUD operations, shopping cart management, and order processing.

## Technologies Used
- Java 17
- Spring Boot 4.0
- Spring Security (JWT Authentication)
- Spring Data JPA
- MySQL
- Maven
- Insomnia (API Testing)

## Project Structure

## Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /register | Register new user |
| POST | /login | Login and get JWT token |

## API Endpoints

### Phase 1: Categories
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /categories | Get all categories |
| GET | /categories/{id} | Get category by ID |
| GET | /categories/{id}/products | Get products in category |
| POST | /categories | Create category (ADMIN only) |
| PUT | /categories/{id} | Update category (ADMIN only) |
| DELETE | /categories/{id} | Delete category (ADMIN only) |

### Phase 2: Products
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /products | Get all products |
| GET | /products?cat={id} | Filter by category |
| GET | /products?minPrice={x}&maxPrice={y} | Filter by price range |
| GET | /products?name={name} | Search by name (Bonus Feature) |
| GET | /products/count | Get total product count (Bonus Feature) |
| POST | /products | Create product (ADMIN only) |
| PUT | /products/{id} | Update product (ADMIN only) |

### Phase 3: Shopping Cart
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /cart | Get user's cart |
| POST | /cart/products/{id} | Add product to cart |
| PUT | /cart/products/{id} | Update quantity |
| DELETE | /cart | Clear cart |

### Phase 4: User Profile
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /profile | Get user profile |
| PUT | /profile | Update user profile |

### Phase 5: Checkout
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /orders | Create order from cart |
| GET | /orders | Get user's order history |

## How to Run

### 1. Database Setup
Run the grocery_store.sql script in MySQL Workbench.
Database name: grocerystore

### 2. Environment Variables

### 3. Run the Backend
Run ECommerceApplication.java in IntelliJ IDEA.

### 4. Run the Frontend
Open index.html in browser using IntelliJ's built-in web server.

## Testing with Insomnia
Import the capstone-insomnia_collections.yaml file to test all API endpoints.

## Demo Users
| Username | Password | Role |
|----------|----------|------|
| admin | password | ADMIN |
| user | password | USER |
| myuser | mypass123 | ADMIN |

## Bonus Features
- Search products by name: GET /products?name=apple
- Get total product count: GET /products/count
- Full JavaDoc documentation on all controllers and services

## Key Learnings
- Building REST APIs with Spring Boot
- JWT authentication and authorization
- Database design with JPA and Hibernate
- API testing with Insomnia
- Error handling and validation
- Version control with Git and GitHub

## Author
Zebib Mohammed

## Date
June 2026
