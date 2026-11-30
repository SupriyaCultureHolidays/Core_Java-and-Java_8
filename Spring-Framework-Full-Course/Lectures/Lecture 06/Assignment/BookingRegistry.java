// Part A4 — Refactor করে বের করা তৃতীয় ক্লাস (sec-39, Single Responsibility)।
// cycle হচ্ছিল কারণ "কোন রুম বুক হয়েছে" ডেটাটা BookingService-এর ভেতরে আটকে ছিল, অথচ
// RoomService-এরও সেটা লাগে। সেই shared দায়িত্বটা আলাদা ক্লাসে সরিয়ে দিলেই দুজনে
// একে অপরকে ছাড়াই এই ক্লাসের উপর নির্ভর করতে পারে।
//
// A1–A3 করার সময় এই ক্লাসে @Component দিও না (বা ফাইলটাই পরে বানাও)।
package in.practice.hotel;

// import org.springframework.stereotype.Component;

// A4-এ @Component বসাও
public class BookingRegistry {

    // private final Set<String> bookedRooms = new HashSet<>();

    // add(String room)       — bookedRooms-এ যোগ করবে
    // isBooked(String room)  — contains() রিটার্ন করবে

    // ভেবে দেখো (sec-43): এই ক্লাস state রাখে (bookedRooms)। তবু singleton রাখা ঠিক কেন?
    // যদি prototype করো, BookingService আর RoomService কি একই তালিকা দেখবে?
    // -> ?
}
