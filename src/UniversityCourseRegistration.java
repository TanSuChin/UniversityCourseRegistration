import java.util.Set;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class UniversityCourseRegistration {

    public static void main(String[] args) {
        // TASK 1
        System.out.println("TASK 1-----------------------------------------------");
        CopyOnWriteArrayList<String> registrations = new CopyOnWriteArrayList<>();

        String[] courses = {
                "Software Engineering",
                "Real-Time Programming",
                "Human Computer Interaction",
                "Database Management",
                "Artificial Intelligence"
        };

        int i = 1;
        while (i <= 50) {
            String studentID = String.format("A%03d", i);
            String course = courses[(i - 1) % courses.length];
            String record = studentID + " - " + course;
            registrations.add(record);
            i++;
        }

        System.out.println("\nAll Registration Records:");
        for (String registration : registrations) {
            System.out.println(registration);
        }

        System.out.println("\nTotal Registration Requests: " + registrations.size());

        String searchCourse = "Real-Time Programming";
        System.out.println("Check Course: " + searchCourse);
        System.out.println("Course Exists: " + registrations.contains("A002 - " + searchCourse));

        System.out.println("\nRegistration at Index 10: " + registrations.get(10));

        // TASK 2
        System.out.println("\nTASK 2-----------------------------------------------");
        Set<String> courseCodes = ConcurrentHashMap.newKeySet();

        courseCodes.add("STIWK3014");
        courseCodes.add("STIA1123");
        courseCodes.add("STIN1014");
        courseCodes.add("STKM1113");
        courseCodes.add("STID1103");

        boolean duplicateCourse = courseCodes.add("STIWK3014");
        System.out.println("Attempt to Add Duplicate Course: STIWK3014");
        System.out.println("Duplicate Addition State: " + duplicateCourse);

        System.out.println("\nAll Unique Course Codes:");
        for (String code : courseCodes) {
            System.out.println(code);
        }

        String searchCode = "STIN1014";
        System.out.println("\nCheck Course Code: " + searchCode);
        System.out.println("Course Exists: " + courseCodes.contains(searchCode));

        String removeCode = "STID1103";
        boolean removed = courseCodes.remove(removeCode);
        System.out.println("\nRemove Course Code: " + removeCode);
        System.out.println("Removed State: " + removed);
        System.out.println("Total Unique Course Codes: " + courseCodes.size());

        // TASK 3
        System.out.println("\nTASK 3-----------------------------------------------");
        ConcurrentHashMap<String, String> studentRegistrations = new ConcurrentHashMap<>();

        String[] courseCodeList = {
                "STIWK3014",
                "STIA1123",
                "STIN1014",
                "STKM1113",
                "STID1103"
        };

        int c = 1;
        while (c <= 50) {
            String studentID = String.format("A%03d", c);
            String courseCode = courseCodeList[(c - 1) % courseCodeList.length];
            studentRegistrations.put(studentID, courseCode);
            c++;
        }

        String searchStudent = "A001";
        System.out.println("Search Student ID: " + searchStudent);
        System.out.println("Registered Course: " + studentRegistrations.get(searchStudent));

        String updateStudent = "A001";
        String newCourse = "STIA1123";
        String oldCourse = studentRegistrations.get(updateStudent);
        studentRegistrations.replace(updateStudent, newCourse);

        System.out.println("\nUpdate Student Registration:");
        System.out.println("Student ID: " + updateStudent);
        System.out.println("Old Course: " + oldCourse);
        System.out.println("New Course: " + studentRegistrations.get(updateStudent));

        String checkStudent = "A002";
        System.out.println("\nCheck Student ID: " + checkStudent);
        System.out.println("Student Exists: " + studentRegistrations.containsKey(checkStudent));

        String removeStudent = "A003";
        String removedRegistration = studentRegistrations.remove(removeStudent);
        System.out.println("\nRemove Student Registration:");
        System.out.println("Student ID: " + removeStudent);
        System.out.println("Removed Course: " + removedRegistration);

        System.out.println("\nAll Student Registration Records:");
        for (Map.Entry<String, String> entry : studentRegistrations.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
        //Map.Entry = one key-value pair in map
        //.entrySet() = get all key-value pair from map

        // TASK 4
        System.out.println("\nTASK 4-----------------------------------------------");
        ConcurrentLinkedQueue<String> registrationRequests = new ConcurrentLinkedQueue<>();

        registrationRequests.offer("A051 requests STIWK3014");
        registrationRequests.offer("A052 requests STIA1123");
        registrationRequests.offer("A053 requests STIN1014");
        registrationRequests.offer("A054 requests STKM1113");
        registrationRequests.offer("A055 requests STID1103");

        System.out.println("First Registration Request:" + registrationRequests.peek());
        System.out.println("\nProcessing Registration Requests:");
        while (!registrationRequests.isEmpty()) {
            String request = registrationRequests.poll();
            System.out.println("Processing: " + request);
        }

        // TASK 5
        System.out.println("\nTASK 5-----------------------------------------------");
        ConcurrentHashMap<String, Long> courseCounts = new ConcurrentHashMap<>();

        System.out.println("Number of Students per Course:");
        for (String courseCode : courseCodeList) {
            long count = studentRegistrations.values().parallelStream().filter(code -> code.equals(courseCode)).count();
            courseCounts.put(courseCode, count);
            System.out.println(courseCode + " : " + count + " students");
        }

        String mostPopularCourse = "";
        long highestCount = -1;
        for (Map.Entry<String, Long> entry : courseCounts.entrySet()) {
            if (entry.getValue() > highestCount) {
                highestCount = entry.getValue();
                mostPopularCourse = entry.getKey();
            }
        }

        System.out.println("\nMost Popular Course: " + mostPopularCourse);
        System.out.println("Highest Course Registration: " + highestCount + " students");

        System.out.println("\nParallel Stream Thread Information:");

        studentRegistrations.entrySet().parallelStream().forEach(entry -> {
            System.out.println("Thread: " + Thread.currentThread().getName() + " | Student: " + entry.getKey() + " | Course: " + entry.getValue());
        });
        System.out.println("\nPROGRAM COMPLETED-----------------------------------------------");
    }
}