function openGift() {
    const box = document.getElementById("giftBox");
    if (box.classList.contains("opened")) return;

    box.classList.add("opened");

    setTimeout(() => {
        document
          .getElementById("flowersSurprise")
          .classList.add("show");
    }, 700);

    setTimeout(() => {
        document
          .getElementById("giftMessage")
          .classList.add("show");
    }, 1600);
}
