<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Fantasy Tavern Bounty Board</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h3>Fantasy Tavern Bounty Board</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");

                        if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Bounty Posted Successfully!</h5>
                        <p class="mb-0">Your monster bounty has been added to the board.</p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Post Bounty!</h5>
                        <p class="mb-0">Please try again.</p>
                    </div>

                    <%
                            }
                    %>

                    <div class="d-grid gap-2">
                        <a href="${pageContext.request.contextPath}/index.jsp"
                           class="btn btn-primary">Back to Home</a>

                        <a href="${pageContext.request.contextPath}/bounty-board.jsp"
                           class="btn btn-outline-secondary">Post Another Bounty</a>
                    </div>

                    <%
                        } else {
                    %>

                    <form action="bounty" method="post">

                        <div class="mb-3">
                            <label for="monsterName" class="form-label">Monster Name:</label>
                            <input type="text" class="form-control"
                                   id="monsterName" name="monsterName" required>
                        </div>

                        <div class="mb-3">
                            <label for="dangerRank" class="form-label">Danger Rank:</label>
                            <select class="form-select" id="dangerRank"
                                    name="dangerRank" required>
                                <option value="">Select Danger Rank</option>
                                <option value="S">S</option>
                                <option value="A">A</option>
                                <option value="B">B</option>
                                <option value="C">C</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="rewardGold" class="form-label">Reward Gold:</label>
                            <input type="number" class="form-control"
                                   id="rewardGold" name="rewardGold"
                                   min="0" required>
                        </div>

                        <div class="mb-3">
                            <label for="lastSeenRegion" class="form-label">Last Seen Region:</label>
                            <input type="text" class="form-control"
                                   id="lastSeenRegion" name="lastSeenRegion" required>
                        </div>

                        <div class="form-check mb-3">
                            <input type="checkbox" class="form-check-input"
                                   id="aliveOnly" name="aliveOnly" value="true">
                            <label for="aliveOnly" class="form-check-label">
                                Alive Only
                            </label>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Post Bounty">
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