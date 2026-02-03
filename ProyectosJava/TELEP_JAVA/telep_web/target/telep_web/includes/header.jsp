<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>TELEP</title>

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">

    <!-- CSS GLOBAL TELEP -->
    <link href="<%= request.getContextPath() %>/css/telep.css" rel="stylesheet">
</head>

<body>

<!-- ===== NAVBAR TELEP ===== -->
<nav class="navbar navbar-expand-lg telep-navbar">
    <div class="container-fluid">

        <!-- LOGO -->
        <a class="navbar-brand d-flex align-items-center" href="<%= request.getContextPath() %>/dashboard.jsp">
            <img src="<%= request.getContextPath() %>/images/logo.png"
                 alt="Logo TELEP"
                 class="telep-navbar-logo">
            <span class="ms-2 telep-navbar-title">Formulario</span>
        </a>

        <!-- BOTÓN RESPONSIVE -->
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#telepNavbar">
            <span class="navbar-toggler-icon"></span>
        </button>

        <!-- MENÚ DERECHO -->
        <div class="collapse navbar-collapse justify-content-end" id="telepNavbar">
            <ul class="navbar-nav mb-2 mb-lg-0">

                <li class="nav-item">
                    <a class="nav-link" href="<%= request.getContextPath() %>/dashboard.jsp">
                        <i class="bi bi-house-fill"></i> Inicio
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link text-danger" href="<%= request.getContextPath() %>/logout">
                        <i class="bi bi-box-arrow-right"></i> Salir
                    </a>
                </li>

            </ul>
        </div>
    </div>
</nav>
