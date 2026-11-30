// Part B — Singleton Bean (sec-40), যার ভেতরে একটা Prototype Bean inject হচ্ছে।
// B3-এর ফাঁদটা এখানেই: prototype মানে "container থেকে চাইলে নতুন অবজেক্ট",
// "singleton-এর মেথড যতবার চলবে ততবার নতুন অবজেক্ট" না।
package in.practice.hotel;

// import org.springframework.stereotype.Component;

// @Component বসাও (scope কিছু না দিলে ডিফল্ট singleton)
public class FrontDesk {

    // private final GuestRequest guestRequest;

    // constructor — FrontDesk(GuestRequest guestRequest)
    // — "FrontDesk created" print করো

    // handle()
    // — "Handling GuestRequest: " + guestRequest.getId() print করো

    // ── ভেবে দেখো ──
    // handle() দুবার কল করলে দুবারই একই id আসে কেন? GuestRequest কখন, কতবার তৈরি হলো?
    // -> ?

    // ── Bonus (নোটে নেই, PracticeQuestions.pdf Q9-এ আছে) ──
    // প্রতিবার handle()-এ নতুন GuestRequest পেতে GuestRequest-এর বদলে
    //   ObjectProvider<GuestRequest> provider   (org.springframework.beans.factory.ObjectProvider)
    // inject করো, আর handle()-এর ভেতরে provider.getObject() কল করো। এবার id কি বাড়ছে?
}
