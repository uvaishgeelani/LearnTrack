# Design Notes

## ArrayList vs. Arrays
I used `ArrayList` in `StudentService`, `CourseService`, and `EnrollmentService` because I don't know ahead of time how many students, courses, or enrollments a user will add. With a normal array, I'd have to pick a fixed size up front and write extra code to resize it or keep track of used indexes. `ArrayList` grows on its own as new records come in. In `listStudents()` and `listCourses()`, I return `new ArrayList<>(...)` instead of the original list so the UI layer can't directly alter the service's internal list.

## Static Members
I used `static` in `IdGenerator` for the three counters (`studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`) and the `getNext...Id()` methods. Since IDs need to stay sequential across the entire run, keeping the counters on the class itself was cleaner than creating an `IdGenerator` instance and passing it into every service constructor. I also made the constructor `private` so the class isn't instantiated.

## Inheritance
Both `Student` and `Trainer` extend `Person`. Putting shared fields like `id`, `firstName`, `lastName`, and `email` (along with their getters and setters) in `Person` saved me from repeating the same fields and methods in both subclasses. It also let me override `getDisplayName()` in each class to include specific info like batch or years of experience, and loop through an `ArrayList<Person>` in `Main` (Option 4) to print each person without checking their exact type first.