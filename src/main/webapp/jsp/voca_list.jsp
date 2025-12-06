<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.functions" prefix="fn"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Vocabulary List</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link rel="stylesheet"
	href="https://cdn.datatables.net/1.13.6/css/dataTables.bootstrap5.min.css">
<link rel="stylesheet"
	href="https://cdn.datatables.net/2.3.2/css/dataTables.dataTables.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<style>
/* * UI DESIGN STYLES TO MATCH THE SCREENSHOT 
 */
/* Add this new CSS rule to remove default browser spacing */
body, html {
	margin: 0;
	padding: 0;
	width: 100%;
	height: 100%;
}

.main-card {
	background-color: white;
	border: 1px solid var(--border-color);
	border-radius: 5px;
	box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
	overflow: hidden;
}

.card-header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	gap: 10px;
}

.add-new-button {
	background-color: #4CAF50;
	color: white;
	border: none;
	padding: 8px 15px;
	border-radius: 4px;
	cursor: pointer;
	font-size: 0.9em;
	margin-right: 15px;
}

.add-new-button:hover {
	background-color: #45a049;
}

.search-container {
	display: flex;
	flex-grow: 1;
	/* Add this line to set a maximum width for the search container */
	max-width: 300px; /* Adjust this value to your desired size */
}

.search-container input {
	padding: 8px;
	border: 1px solid var(--border-color);
	border-radius: 4px 0 0 4px;
	border-right: none;
}

.search-container button {
	background-color: #ddd;
	border: 1px solid var(--border-color);
	padding: 8px 10px;
	border-radius: 0 4px 4px 0;
	cursor: pointer;
	font-size: 0.9em;
	color: var(--dark-text);
}

.search-container button:hover {
	background-color: #ccc;
}

.table {
	width: 100%;
	border-collapse: collapse;
}

.table thead th {
	background-color: var(--table-header-bg);
	color: var(--dark-text);
	font-weight: bold;
	padding: 10px;
	text-align: left;
	border-bottom: 2px solid var(--border-color);
	font-size: 0.9em;
}

.table tbody td {
	padding: 10px;
	border-bottom: 1px solid var(--border-color);
	font-size: 0.9em;
}

.table tbody tr:last-child td {
	border-bottom: none;
}

.action-buttons button {
	display: inline-block;
	padding: 5px 10px;
	margin-right: 5px;
	border-radius: 4px;
	text-decoration: none;
	font-size: 0.9em;
	cursor: pointer;
	border: 1px solid transparent;
}

.refresh-button {
	background-color: #4CAF50;
	color: white;
	border: none;
	padding: 8px 15px;
	border-radius: 4px;
	cursor: pointer;
	font-size: 0.9em;
}

.refresh-button {
	background-color: #5bc0de;
}

.refresh-button:hover {
	background-color: #31b0d5;
}

.action-buttons>.edit-btn {
	background-color: #4CAF50;
	color: white;
	border: none;
}

.action-buttons>.edit-btn:hover {
	background-color: #4CAF50;
}
.action-buttons>.delete-btn {
	background-color: #d33;
	color: white;
	border: none;
}

.action-buttons>.delete-btn:hover {
	background-color: #d33;
}

.status-published {
	color: green;
}

.status-unpublished {
	color: red;
}

.card-header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	gap: 10px; /* Provides consistent spacing between elements */
	margin: 10px;
}

.rightside {
	display: flex;
	gap: 10px;
}

.search-container {
	display: flex;
	flex-grow: 1; /* Allows the search bar to fill the available space */
}

#customSearchInput {
	border-radius: 4px 0 0 4px;
	border-right: none;
	flex-grow: 1;
	border-color: #c9550c;
}

#customSearchButton {
	border-radius: 0 4px 4px 0;
}
</style>
</head>
<body>
	<div style="margin: 0; padding: 0;">
		<c:import url="admin_menu.jsp"></c:import>
	</div>
	<div class="container-fluid py-3">

		<div id="inlineUpdateForm" class="custom-modal" style="display: none;">
			<div class="modal-dialog modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Update Vocabulary</h5>
						<button type="button" class="btn-close" onclick="hideUpdateForm()"></button>
					</div>
					<div class="modal-body">
						<form action="admin?mode=VOCA_UPDATE" method="post"
							class="row g-3">
							<input type="hidden" id="update_voca_id" name="voca_id">
							<div class="col-md-6">
								<label class="form-label">Lesson</label> <select
									class="form-select" id="update_lesson_id" name="lesson_id">
									<c:forEach var="lesson" items="${lessons}">
										<option value="${lesson.lesson_id}">${lesson.lesson_name}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-md-6">
								<label class="form-label">Romaji</label> <input type="text"
									class="form-control" id="update_romaji" name="romaji" required>
							</div>
							<div class="col-md-6">
								<label class="form-label">Meaning</label> <input type="text"
									class="form-control" id="update_meaning" name="meaning"
									required>
							</div>
							<div class="col-md-6">
								<label class="form-label">Japanese</label> <input type="text"
									class="form-control" id="update_japan" name="japan" required>
							</div>
							<div class="col-md-6">
								<label class="form-label">Audio</label> <select
									class="form-select" id="update_audio_id" name="audio_id">
									<c:forEach var="audio" items="${audioes}">
										<option value="${audio.audio_id}">${audio.audiofile_path}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-md-6">
								<label class="form-label">Image</label> <select
									class="form-select" id="update_image_id" name="image_id">
									<c:forEach var="image" items="${images}">
										<option value="${image.image_id}">${image.imagefile_path}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-12 mt-2">
								<div class="d-flex justify-content-end gap-2">
									<button type="button" class="btn btn-secondary"
										onclick="hideUpdateForm()">Cancel</button>
									<button type="submit" class="btn btn-primary">Save
										Changes</button>
								</div>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>

		<div id="inlineAddForm" class="custom-modal" style="display: none;">
			<div class="modal-dialog modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Add New Vocabulary</h5>
						<button type="button" class="btn-close" onclick="hideAddForm()"></button>
					</div>
					<div class="modal-body">
						<form action="admin?mode=VOCA_ADD" method="post" class="row g-3">
							<div class="col-md-6">
								<label class="form-label">Lesson</label> <select
									class="form-select" id="add_lesson_id" name="lesson_id">
									<c:forEach var="lesson" items="${lessons}">
										<option value="${lesson.lesson_id}">${lesson.lesson_name}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-md-6">
								<label class="form-label">Romaji</label> <input type="text"
									class="form-control" id="add_romaji" name="romaji"
									placeholder="Enter Romaji" required>
							</div>
							<div class="col-md-6">
								<label class="form-label">Meaning</label> <input type="text"
									class="form-control" id="add_meaning" name="meaning"
									placeholder="Enter Meaning" required>
							</div>
							<div class="col-md-6">
								<label class="form-label">Japanese</label> <input type="text"
									class="form-control" id="add_japan" name="japan"
									placeholder="Enter Japanese" required>
							</div>
							<div class="col-md-6">
								<label class="form-label">Audio</label> <select
									class="form-select" id="add_audio_id" name="audio_id">
									<c:forEach var="audio" items="${audioes}">
										<option value="${audio.audio_id}">${audio.audiofile_path}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-md-6">
								<label class="form-label">Image</label> <select
									class="form-select" id="add_image_id" name="image_id">
									<c:forEach var="image" items="${images}">
										<option value="${image.image_id}">${image.imagefile_path}</option>
									</c:forEach>
								</select>
							</div>
							<input type="hidden" id="add_status" name="status">
							<div class="col-12 mt-2">
								<div class="d-flex justify-content-end gap-2">
									<button type="button" class="btn btn-secondary"
										onclick="hideAddForm()">Cancel</button>
									<button type="submit" class="btn btn-primary">Add
										Vocabulary</button>
								</div>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>

		<div class="main-card">
			<div class="card-header">
				<button class="add-new-button" onclick="showAddForm()">Add
					New</button>
				<div class="rightside">
					<div class="search-container">
						<input type="text" id="customSearchInput" class="form-control"
							placeholder="Search..." aria-label="Search">
						<button class="btn btn-secondary" id="customSearchButton">
							<i class="fas fa-search"></i>
						</button>
					</div>
					<button class="refresh-button" onclick="refresh()">
						<i class="fas fa-sync-alt"></i> Refresh
					</button>
				</div>


			</div>
			<div class="card-body p-0">
				<div class="table-responsive">
					<table class="table" id="dataTable">
						<thead>
							<tr>
								<th>ID</th>
								<th>Lesson</th>
								<th>Romaji</th>
								<th>Meaning</th>
								<th>Japanese</th>
								<th>Audio</th>
								<th>Image</th>
								<th>Actions</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="voca" items="${vocas}">
								<tr>
									<td>${voca.id}</td>
									<td>${voca.lesson_id}</td>
									<td>${voca.romaji}</td>
									<td>${voca.meaning}</td>
									<td>${voca.japan}</td>
									<td>
										<c:if test="${voca.audio_id != null}">
											<span class="status-published"><i class="fas fa-microphone"></i></span>
										</c:if>
										<c:if test="${voca.audio_id == null}">
											<span class="status-unpublished"><i class="fas fa-times"></i></span>
										</c:if>
									</td>
									<td>
										<c:if test="${voca.image_id != null}">
											<span class="status-published"><i class="fas fa-image"></i></span>
										</c:if>
										<c:if test="${voca.image_id == null}">
											<span class="status-unpublished"><i class="fas fa-times"></i></span>
										</c:if>
									</td>
									<td>
										<div class="action-buttons">
											<button class="edit-btn"
												onclick="showUpdateForm(${voca.id}, ${voca.lesson_id}, '${fn:escapeXml(voca.romaji)}', '${fn:escapeXml(voca.meaning)}', '${fn:escapeXml(voca.japan)}', ${voca.audio_id}, ${voca.image_id})">
												Edit</button>
											<button class="delete-btn"
												onclick="confirmDelete(event, ${voca.id})">Delete
											</button>
										</div>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
	<script
		src="https://cdn.datatables.net/1.13.6/js/jquery.dataTables.min.js"></script>
	<script
		src="https://cdn.datatables.net/1.13.6/js/dataTables.bootstrap5.min.js"></script>
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
	<script>
		// The JavaScript has been cleaned up and simplified.
		$(document).ready(function() {
			const dataTable = $('#dataTable').DataTable({
		        responsive: true,
		        paging: true,
		        searching: true, // Enable DataTables' built-in searching
		        info: true,
		        language: {
		            lengthMenu: "Show _MENU_ entries",
		            info: "Showing _START_ to _END_ of _TOTAL_ entries",
		            infoEmpty: "Showing 0 to 0 of 0 entries",
		            infoFiltered: "(filtered from _MAX_ total entries)",
		            paginate: {
		                first: "First",
		                last: "Last",
		                next: "Next",
		                previous: "Previous"
		            }
		        },
		        dom: 'rt<"bottom"lip><"clear">',
		    });

		    // Custom search functionality
		    $('#customSearchInput').on('keyup', function() {
		        dataTable.search(this.value).draw();
		    });

		    $('#customSearchButton').on('click', function() {
		        var searchTerm = $('#customSearchInput').val();
		        dataTable.search(searchTerm).draw();
		    });

		});

		function refresh() {
			window.location.href = 'admin?mode=VOCALIST';
		}
		
		function showUpdateForm(id, lesson_id, romaji, meaning, japan, audio_id, image_id) {
			document.getElementById('inlineUpdateForm').style.display = 'flex';
			document.getElementById('update_voca_id').value = id;
			document.getElementById('update_romaji').value = romaji;
			document.getElementById('update_meaning').value = meaning;
			document.getElementById('update_japan').value = japan;
			
			const lessonSelect = document.getElementById('update_lesson_id');
			for (let i = 0; i < lessonSelect.options.length; i++) {
				if (lessonSelect.options[i].value == lesson_id) {
					lessonSelect.selectedIndex = i;
					break;
				}
			}
			
			const audioSelect = document.getElementById('update_audio_id');
			for (let i = 0; i < audioSelect.options.length; i++) {
				if (audioSelect.options[i].value == audio_id) {
					audioSelect.selectedIndex = i;
					break;
				}
			}
			
			const imageSelect = document.getElementById('update_image_id');
			for (let i = 0; i < imageSelect.options.length; i++) {
				if (imageSelect.options[i].value == image_id) {
					imageSelect.selectedIndex = i;
					break;
				}
			}
			
			document.body.style.overflow = 'hidden';
		}
		
		function showAddForm() {
			document.getElementById('inlineAddForm').style.display = 'flex';
			document.body.style.overflow = 'hidden';
		}
		
		function hideUpdateForm() {
			document.getElementById('inlineUpdateForm').style.display = 'none';
			document.body.style.overflow = 'auto';
		}
		
		function hideAddForm() {
			document.getElementById('inlineAddForm').style.display = 'none';
			document.body.style.overflow = 'auto';
		}
		
		function confirmDelete(event, id) {
			event.preventDefault();
			Swal.fire({
				title: 'Delete Vocabulary?',
				text: "This action cannot be undone!",
				icon: 'warning',
				showCancelButton: true,
				confirmButtonColor: '#d33',
				cancelButtonColor: '#6c757d',
				confirmButtonText: 'Delete',
				cancelButtonText: 'Cancel',
				reverseButtons: true,
				focusCancel: true
			}).then((result) => {
				if (result.isConfirmed) {
					window.location.href = 'admin?id=' + id + '&mode=VOCA_DELETE';
				}
			});
		}
		
		<c:if test="${not empty successMessage}">
		Swal.fire({
			icon: 'success',
			title: 'Success',
			text: '${successMessage}',
			confirmButtonColor: '#c9550c',
			confirmButtonText: 'OK'
		});
		</c:if>
		
		<c:if test="${not empty updateSuccessMessage}">
		Swal.fire({
			icon: 'success',
			title: 'Vocabulary Updated',
			text: '${updateSuccessMessage}',
			confirmButtonColor: '#c9550c',
			confirmButtonText: 'OK'
		});
		</c:if>
		
		<c:if test="${not empty addSucceessMessage}">
		Swal.fire({
			icon: 'success',
			title: 'Vocabulary Added',
			text: '${addSucceessMessage}',
			confirmButtonColor: '#c9550c',
			confirmButtonText: 'OK'
		});
		</c:if>
	</script>
</body>
</html>