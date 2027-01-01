<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>UFO Sighting Registry</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">

                <div class="card-header bg-primary text-white text-center">
                    <h3>UFO Sighting Registry</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");

                        if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Sighting Saved Successfully!</h5>
                        <p class="mb-0">Your UFO sighting has been registered.</p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Save Sighting!</h5>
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

                        <a href="${pageContext.request.contextPath}/ufo-sighting.jsp"
                           class="btn btn-outline-secondary">
                            Add Another Sighting
                        </a>

                    </div>

                    <%
                        } else {
                    %>

                    <form action="ufo" method="post">

                        <div class="mb-3">
                            <label for="witnessAlias" class="form-label">
                                Witness Alias:
                            </label>

                            <input type="text" class="form-control"
                                   id="witnessAlias" name="witnessAlias" required>
                        </div>

                        <div class="mb-3">
                            <label for="coordinatesOrCity" class="form-label">
                                Coordinates or City:
                            </label>

                            <input type="text" class="form-control"
                                   id="coordinatesOrCity" name="coordinatesOrCity" required>
                        </div>

                        <div class="mb-3">
                            <label for="craftShape" class="form-label">
                                Craft Shape:
                            </label>

                            <select class="form-select" id="craftShape"
                                    name="craftShape" required>
                                <option value="">Select Shape</option>
                                <option value="Disc">Disc</option>
                                <option value="Triangle">Triangle</option>
                                <option value="Orb">Orb</option>
                                <option value="Cigar">Cigar</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="sightingTime" class="form-label">
                                Sighting Time:
                            </label>

                            <input type="time" class="form-control"
                                   id="sightingTime" name="sightingTime" required>
                        </div>

                        <div class="form-check mb-3">
                            <input type="checkbox" class="form-check-input"
                                   id="abductionAttempted"
                                   name="abductionAttempted" value="true">

                            <label for="abductionAttempted" class="form-check-label">
                                Abduction Attempted
                            </label>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Submit Sighting">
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