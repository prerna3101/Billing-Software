# Billing Software

## 📌 Project Overview
This project is a simple **Billing Software backend** built using **Java + Spring Boot**.  
It follows the **MVC architecture** with separate layers for controller, service, repository, model, DTO, and exception handling.  
The application supports **Product Management**, **Customer Management**, and **Invoice Management**, with proper validation and error handling.


## 📌 API List

### Product APIs
- `POST /products` → Add new product  
- `GET /products` → Get all products  
- `GET /products/{id}` → Get product by ID  
- `PUT /products/{id}` → Update product by ID  
- `DELETE /products/{id}` → Delete product by ID  

### Customer APIs
- `POST /customers` → Add new customer  
- `GET /customers` → Get all customers  
- `GET /customers/{id}` → Get customer by ID  
- `DELETE /customers/{id}` → Delete customer by ID  

### Invoice APIs
- `POST /invoices` → Create new invoice (using `InvoiceRequestDTO`)  
- `GET /invoices` → Get all invoices  
- `GET /invoices/{id}` → Get invoice by ID (returns `InvoiceResponseDTO`)  
- `DELETE /invoices/{id}` → Delete invoice by ID  


## 🚀 Testing
All APIs are tested using **Postman** with validation for:
- Wrong product ID  
- Wrong customer ID  
- Insufficient stock  
- Empty invoice items  
