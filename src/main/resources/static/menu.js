function toggleDetail() {
    // 背景を暗くするためにjsも操作する
    const detail = document.querySelector(".study-detail");
    const overlay = document.querySelector(".overlay");
    detail.classList.toggle("hidden");
    overlay.classList.toggle("hidden");
}