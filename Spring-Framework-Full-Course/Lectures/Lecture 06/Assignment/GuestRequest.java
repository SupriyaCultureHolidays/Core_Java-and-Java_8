// Part B — Prototype Bean (sec-41)।
// প্রতিটা অতিথির অনুরোধ আলাদা — একজনের "extra towel" আরেকজনের অনুরোধে মিশে গেলে বিপদ।
// তাই এটা stateful, আর stateful অবজেক্টের জন্য prototype ঠিক (sec-43)।
package in.practice.hotel;

// import org.springframework.context.annotation.Scope;
// import org.springframework.stereotype.Component;

// @Component বসাও
// @Scope("prototype") বসাও
public class GuestRequest {

    // private static int counter = 0;
    // private final int id = ++counter;
    //   — প্রতিটা নতুন অবজেক্ট আলাদা id পাবে, তাই কোন অবজেক্ট ব্যবহার হচ্ছে চেনা যাবে

    // constructor — "GuestRequest created: <id>" print করো

    // getId()
}
