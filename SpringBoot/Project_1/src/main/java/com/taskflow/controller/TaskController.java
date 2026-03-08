package com.taskflow.controller;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║                         TASK CONTROLLER                                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ RESTful API endpoints for Task management.                                    ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: RESTful API Design                                                   ║
 * ║                                                                               ║
 * ║ REST (Representational State Transfer) conventions:                           ║
 * ║                                                                               ║
 * ║ GET    /api/tasks       → Get all tasks (with pagination)                     ║
 * ║ GET    /api/tasks/{id}  → Get one task by ID                                  ║
 * ║ POST   /api/tasks       → Create new task                                     ║
 * ║ PUT    /api/tasks/{id}  → Update entire task                                  ║
 * ║ PATCH  /api/tasks/{id}  → Partial update                                      ║
 * ║ DELETE /api/tasks/{id}  → Delete task                                         ║
 * ║                                                                               ║
 * ║ Resources are nouns (tasks), not verbs (getTasks)                             ║
 * ║ Use HTTP methods for actions                                                  ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: @PathVariable and @RequestParam                                      ║
 * ║                                                                               ║
 * ║ @PathVariable - Extract value from URL path:                                  ║
 * ║   @GetMapping("/{id}")                                                        ║
 * ║   public Task getTask(@PathVariable Long id)                                  ║
 * ║   // GET /api/tasks/123 → id = 123                                            ║
 * ║                                                                               ║
 * ║ @RequestParam - Extract query parameters:                                     ║
 * ║   @GetMapping                                                                 ║
 * ║   public List<Task> getTasks(@RequestParam(defaultValue = "0") int page,      ║
 * ║                               @RequestParam(required = false) String status)  ║
 * ║   // GET /api/tasks?page=0&status=PENDING                                     ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Getting Current User                                                 ║
 * ║                                                                               ║
 * ║ After JWT authentication, Spring Security puts user in SecurityContext.       ║
 * ║ Access it via:                                                                ║
 * ║                                                                               ║
 * ║ OPTION 1: @AuthenticationPrincipal                                            ║
 * ║   public Task create(@AuthenticationPrincipal UserDetails userDetails)        ║
 * ║                                                                               ║
 * ║ OPTION 2: SecurityContextHolder                                               ║
 * ║   Authentication auth = SecurityContextHolder.getContext().getAuthentication();
 * ║   String username = auth.getName();                                           ║
 * ║                                                                               ║
 * ║ We'll create a custom @CurrentUser annotation for cleaner code.               ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ CONCEPT: Pagination with Pageable                                             ║
 * ║                                                                               ║
 * ║ Spring can automatically create Pageable from query params:                   ║
 * ║                                                                               ║
 * ║ @GetMapping                                                                   ║
 * ║ public Page<Task> getTasks(Pageable pageable) { ... }                         ║
 * ║                                                                               ║
 * ║ Automatically handles:                                                        ║
 * ║ - ?page=0&size=10           → Page 0, 10 items                                ║
 * ║ - ?sort=createdAt,desc      → Sort by createdAt descending                    ║
 * ║ - ?sort=priority&sort=title → Multiple sort fields                            ║
 * ║                                                                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║ IMPLEMENTATION NEEDED:                                                        ║
 * ║                                                                               ║
 * ║ @RestController                                                               ║
 * ║ @RequestMapping("/api/tasks")                                                 ║
 * ║ @RequiredArgsConstructor                                                      ║
 * ║ public class TaskController {                                                 ║
 * ║                                                                               ║
 * ║     private final TaskService taskService;                                    ║
 * ║                                                                               ║
 * ║     // GET /api/tasks - Get all tasks for current user (paginated)            ║
 * ║     @GetMapping                                                               ║
 * ║     public ResponseEntity<Page<TaskResponse>> getAllTasks(                    ║
 * ║             @AuthenticationPrincipal UserDetails userDetails,                 ║
 * ║             Pageable pageable) { ... }                                        ║
 * ║                                                                               ║
 * ║     // GET /api/tasks/{id} - Get single task                                  ║
 * ║     @GetMapping("/{id}")                                                      ║
 * ║     public ResponseEntity<TaskResponse> getTask(                              ║
 * ║             @PathVariable Long id,                                            ║
 * ║             @AuthenticationPrincipal UserDetails userDetails) { ... }         ║
 * ║                                                                               ║
 * ║     // POST /api/tasks - Create new task                                      ║
 * ║     @PostMapping                                                              ║
 * ║     public ResponseEntity<TaskResponse> createTask(                           ║
 * ║             @Valid @RequestBody TaskRequest request,                          ║
 * ║             @AuthenticationPrincipal UserDetails userDetails) { ... }         ║
 * ║                                                                               ║
 * ║     // PUT /api/tasks/{id} - Update task                                      ║
 * ║     @PutMapping("/{id}")                                                      ║
 * ║     public ResponseEntity<TaskResponse> updateTask(                           ║
 * ║             @PathVariable Long id,                                            ║
 * ║             @Valid @RequestBody TaskRequest request,                          ║
 * ║             @AuthenticationPrincipal UserDetails userDetails) { ... }         ║
 * ║                                                                               ║
 * ║     // DELETE /api/tasks/{id} - Delete task                                   ║
 * ║     @DeleteMapping("/{id}")                                                   ║
 * ║     public ResponseEntity<Void> deleteTask(                                   ║
 * ║             @PathVariable Long id,                                            ║
 * ║             @AuthenticationPrincipal UserDetails userDetails) { ... }         ║
 * ║                                                                               ║
 * ║     // GET /api/tasks/status/{status} - Filter by status                      ║
 * ║     @GetMapping("/status/{status}")                                           ║
 * ║     public ResponseEntity<List<TaskResponse>> getTasksByStatus(               ║
 * ║             @PathVariable TaskStatus status,                                  ║
 * ║             @AuthenticationPrincipal UserDetails userDetails) { ... }         ║
 * ║ }                                                                             ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// TODO: Implement
