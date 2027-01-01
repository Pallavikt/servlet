<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Cyberware Order</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">

                <div class="card-header bg-primary text-white text-center">
                    <h3>Cyberware Order</h3>
                </div>

                <div class="card-body">

                    <%
                        Integer orderId = (Integer) request.getAttribute("orderId");

                        if (orderId != null) {
                            if (orderId > 0) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Order Placed Successfully!</h5>
                        <p class="mb-0">
                            Your Order ID is:
                            <strong><%= orderId %></strong>
                        </p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Place Order!</h5>
                        <p class="mb-0">Please try again.</p>
                    </div>

                    <%
                            }
                    %>

                    <div class="d-grid gap-2">

                        <a href="${pageContext.request.contextPath}/index.jsp"
                           class="btn btn-primary">
                            Back to Home
                        </a>

                        <a href="${pageContext.request.contextPath}/cyberware-order.jsp"
                           class="btn btn-outline-secondary">
                            Place Another Order
                        </a>

                    </div>

                    <%
                        } else {
                    %>

                    <form action="cyberware" method="post">

                        <div class="mb-3">
                            <label for="runnerHandle" class="form-label">
                                Runner Handle:
                            </label>

                            <input type="text" class="form-control"
                                   id="runnerHandle" name="runnerHandle" required>
                        </div>

                        <div class="mb-3">
                            <label for="implantName" class="form-label">
                                Implant Name:
                            </label>

                            <select class="form-select" id="implantName"
                                    name="implantName" required>
                                <option value="">Select Implant</option>
                                <option value="Kiroshi Optics">Kiroshi Optics</option>
                                <option value="Sandevistan">Sandevistan</option>
                                <option value="Gorilla Arms">Gorilla Arms</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="humanityCost" class="form-label">
                                Humanity Cost:
                            </label>

                            <input type="number" class="form-control"
                                   id="humanityCost" name="humanityCost"
                                   min="0" required>
                        </div>

                        <div class="mb-3">
                            <label for="cryptoCredits" class="form-label">
                                Crypto Credits:
                            </label>

                            <input type="number" class="form-control"
                                   id="cryptoCredits" name="cryptoCredits"
                                   min="0" step="0.01" required>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Place Order">
                        </div>

                    </form>

                    <%
                        }
                    %>

                </div>
            </div>

        </div>
    </div>
</div>

</body>
</html>