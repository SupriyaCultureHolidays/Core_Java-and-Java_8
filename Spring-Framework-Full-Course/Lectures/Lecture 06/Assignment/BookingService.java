// Part A — Circular Dependency-র প্রথম অর্ধেক।
// BookingService রুম বুক করার আগে RoomService-কে জিজ্ঞেস করে "রুমটা খালি তো?"
package in.practice.hotel;

// import org.springframework.context.annotation.Lazy;
// import org.springframework.stereotype.Component;

// @Component বসাও
public class BookingService {

    // ── A1 (constructor injection — cycle দেখা, sec-36) ──
    // field: private final RoomService roomService;
    // field: private final Set<String> bookedRooms = new HashSet<>();
    // constructor: BookingService(RoomService roomService)
    //   — "BookingService created" print করো

    // ── A2 (field injection, sec-38) ──
    // final আর constructor parameter সরিয়ে দাও:
    //   @Autowired private RoomService roomService;
    // — খেয়াল করো: এটা চললেও সমস্যা লুকিয়ে গেল, সমাধান হলো না।
    //   (Spring Boot 2.6+ হলে এটাও ডিফল্টে fail করত — spring.main.allow-circular-references)

    // ── A3 (@Lazy দিয়ে workaround, sec-47) ──
    // আবার constructor-এ ফিরে যাও: BookingService(@Lazy RoomService roomService)
    // — এখানে Spring আসল RoomService না দিয়ে একটা proxy দেয়

    // book(String room)
    // — roomService.isAvailable(room) true হলে bookedRooms-এ যোগ করো,
    //   "Booked: <room>" print করো; নইলে "<room> already booked" print করো

    // getBookedRooms() — Set<String> রিটার্ন করবে (RoomService এটাই ব্যবহার করে — cycle!)

    // ── A4 (আসল সমাধান, sec-39) ──
    // bookedRooms এই ক্লাস থেকে সরিয়ে BookingRegistry-তে নিয়ে যাও।
    // BookingService এখন নেবে RoomService + BookingRegistry (constructor injection, কোনো @Lazy না)
    // — book() এর ভেতরে registry.add(room) কল করবে
    // — getBookedRooms() মেথড মুছে দাও, আর কারও দরকার নেই
}
