$(function () {
    pushHistory();
    window.addEventListener("popstate", function(e) {
        WeixinJSBridge.invoke('closeWindow',{},function(res){ });
    }, false);

    function pushHistory() {
        var state = {
            title: "title",
            url: "#"
        };
        window.history.pushState(state, "title", "#");
    }
});

