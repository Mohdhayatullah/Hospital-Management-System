🚑 Hospital Management System

A full-stack Hospital Management System designed to manage patients, doctors, and appointments with secure role-based access control.

📌 Project Overview

This system allows:

👤 A User to manage multiple patients (family members).

👨‍⚕️ A Doctor to manage their assigned user.

🛠️ An Admin to control system-level access and roles.

The application ensures secure authentication and authorization using modern backend security practices.

🏗️ System Architecture
👥 Role-Based Access Control (RBAC)

ADMIN – Manages users and doctors.

DOCTOR – Views and manages appointments.

USER – Manages family patients and books appointments.

🔁 Relationship Design

One User → Many Patients
(A user can register family members as patients)

One Doctor → One User
(Each doctor account is associated with one system user)

🔐 Backend (Spring Boot)

Built using:

🌱 Spring Boot

🔒 Spring Security

🔑 JWT Authentication

🗄️ PostgreSQL

🐳 Docker Compose (Postgres containerized)

Security Features:

JWT-based authentication

Stateless session management

Role-based endpoint protection

Secure password hashing

🎨 Frontend (React)

⚛️ React (Functional Components + Hooks)

Protected Routes

Role-based Dashboard Redirection

Responsive UI

🚀 Key Features

User Registration & Login

JWT Token Authentication

Profile Management

Role-Based Dashboards

Appointment Booking System

Doctor Management

Secure API Integration

Dockerized Database Setup

🛠️ Tech Stack

Frontend

HTML

CSS

JavaScript

React

Backend

Java

Spring Boot

Spring Security

JWT

Database

PostgreSQL

DevOps

Docker

Docker Compose
