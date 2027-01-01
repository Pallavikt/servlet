<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Media Item Listing</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h3>Vinyl & Cassette Swap Meet</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");

                        if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Listing Added Successfully!</h5>
                        <p class="mb-0">Your media item has been added.</p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Add Listing!</h5>
                        <p class="mb-0">Please try again.</p>
                    </div>

                    <%
                            }
                    %>

                    <div class="d-grid gap-2">
                        <a href="${pageContext.request.contextPath}/index.jsp"
                           class="btn btn-primary">Back to Home</a>

                        <a href="${pageContext.request.contextPath}/media-item.jsp"
                           class="btn btn-outline-secondary">Add Another Listing</a>
                    </div>

                    <%
                        } else {
                    %>

                    <form action="media" method="post">

                        <div class="mb-3">
                            <label for="collectorName" class="form-label">Collector Name:</label>
                            <input type="text" class="form-control"
                                   id="collectorName" name="collectorName" required>
                        </div>

                        <div class="mb-3">
                            <label for="albumTitle" class="form-label">Album Title:</label>
                            <input type="text" class="form-control"
                                   id="albumTitle" name="albumTitle" required>
                        </div>

                        <div class="mb-3">
                            <label for="releaseYear" class="form-label">Release Year:</label>
                            <input type="number" class="form-control"
                                   id="releaseYear" name="releaseYear" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Media Format:</label>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="vinyl" name="mediaFormat"
                                       value="12-inch Vinyl" required>
                                <label for="vinyl" class="form-check-label">
                                    12-inch Vinyl
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="single" name="mediaFormat"
                                       value="7-inch Single">
                                <label for="single" class="form-check-label">
                                    7-inch Single
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="cassette" name="mediaFormat"
                                       value="Cassette">
                                <label for="cassette" class="form-check-label">
                                    Cassette
                                </label>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label for="conditionGrade" class="form-label">
                                Condition:
                            </label>

                            <select class="form-select" id="conditionGrade"
                                    name="conditionGrade" required>
                                <option value="">Select Condition</option>
                                <option value="Mint">Mint</option>
                                <option value="Near Mint">Near Mint</option>
                                <option value="Good">Good</option>
                            </select>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Submit Listing">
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