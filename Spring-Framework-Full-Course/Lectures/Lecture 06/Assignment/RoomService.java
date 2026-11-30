// Part A — Circular Dependency-র দ্বিতীয় অর্ধেক।
// RoomService খালি কিনা জানতে BookingService-এর বুক করা রুমের তালিকা দেখে।
// BookingService -> RoomService -> BookingService ... এই হলো cycle।
package in.practice.hotel;

// import org.springframework.stereotype.Component;

// @Component বসাও
public class RoomService {

    // ── A1–A3 ──
    // field: private final BookingService bookingService;   (A2-তে @Autowired field)
    // constructor: RoomService(BookingService bookingService)
    //   — "RoomService created" print করো

    // isAvailable(String room)
    // — !bookingService.getBookedRooms().contains(room) রিটার্ন করো

    // ── A4 (refactor) ──
    // BookingService-এর বদলে BookingRegistry নাও:
    //   RoomService(BookingRegistry registry)
    // isAvailable(room) -> !registry.isBooked(room)
    //
    // এখন dependency-র দিক:  BookingService ──> RoomService ──> BookingRegistry
    //                         BookingService ─────────────────> BookingRegistry
    // কোনো তীর আর ফিরে আসছে না — cycle নেই।
}

// ── ভেবে দেখো ──
// এই দুটো ক্লাসকে Spring ছাড়া, plain Java-তে "new" দিয়ে একে অপরের constructor-এ বানাতে
// গেলে কী হতো? (sec-37 — StackOverflowError কেন?)
// -> ?
