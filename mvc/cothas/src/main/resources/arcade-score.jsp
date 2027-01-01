<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Arcade High Score</title>

    <!-- Local Bootstrap v5.3.3 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h3>Retro Arcade High-Score Hall of Fame</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");
                        if (saved != null) {
                            if (saved) {
                    %>
                        <div class="alert alert-success text-center">
                            <h5 class="mb-1">High Score Submitted Successfully!</h5>
                            <p class="mb-0">Your arcade score has been added to the Hall of Fame.</p>
                        </div>
                    <%
                            } else {
                    %>
                        <div class="alert alert-danger text-center">
                            <h5 class="mb-1">Failed to Submit High Score!</h5>
                            <p class="mb-0">Please try again.</p>
                        </div>
                    <%
                            }
                    %>
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-primary">Back to Home</a>
                            <a href="${pageContext.request.contextPath}/arcade-score.jsp" class="btn btn-outline-secondary">Submit Another Score</a>
                        </div>
                    <%
                        } else {
                    %>

                    <form action="arcade" method="post">

                        <div class="mb-3">
                            <label for="playerInitials" class="form-label">
                                Player Initials:
                            </label>
                            <input type="text" class="form-control"
                                   id="playerInitials" name="playerInitials"
                                   maxlength="3" required>
                        </div>

                        <div class="mb-3">
                            <label for="arcadeMachine" class="form-label">
                                Arcade Machine:
                            </label>
                            <select class="form-select" id="arcadeMachine"
                                    name="arcadeMachine" required>
                                <option value="">Select Arcade Machine</option>
                                <option value="Pac-Man">Pac-Man</option>
                                <option value="Street Fighter">Street Fighter</option>
                                <option value="Metal Slug">Metal Slug</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="finalScore" class="form-label">
                                Final Score:
                            </label>
                            <input type="number" class="form-control"
                                   id="finalScore" name="finalScore"
                                   min="0" required>
                        </div>

                        <div class="mb-3">
                            <label for="coinsUsed" class="form-label">
                                Coins Used:
                            </label>
                            <input type="number" class="form-control"
                                   id="coinsUsed" name="coinsUsed"
                                   min="0" required>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Submit High Score">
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
