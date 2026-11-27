const menuData = {
  green: {
    name: "Green Garden Kitchen",
    items: [["Mohinga", 3500], ["Tea Leaf Salad", 2800], ["Coconut Noodle Soup", 4200]]
  },
  seoul: {
    name: "Little Seoul",
    items: [["Bibimbap Bowl", 5200], ["Crispy Chicken", 5800], ["Kimbap", 3600]]
  },
  cafe: {
    name: "Daily Grind Café",
    items: [["Iced Latte", 2800], ["Butter Croissant", 2300], ["Chocolate Muffin", 2600]]
  }
};

const demoCart = [];
const demoRestaurants = [
  ["Green Garden Kitchen", "May Thiri", "42 orders"],
  ["Little Seoul", "Ko Zaw", "36 orders"],
  ["Daily Grind Café", "Ei Mon", "28 orders"]
];
const demoPromotions = [];
const demoAds = ["Campus Bookstore — New semester deals"];

function showView(viewId) {
  document.querySelectorAll(".view").forEach(view => {
    view.hidden = view.id !== viewId;
  });
  window.scrollTo({ top: 0, behavior: "smooth" });
}

function notify(message) {
  const messageNode = document.getElementById("message");
  if (messageNode) {
    messageNode.textContent = message;
    messageNode.scrollIntoView({ block: "nearest" });
  } else {
    window.alert(message);
  }
}

function enterDemo(role) {
  document.body.dataset.demoRole = role;
  if (role === "admin") openAdminSection("admin-home");
  showView(role === "admin" ? "admin-view" : role === "owner" ? "owner-view" : "user-view");
}

function renderMenu(restaurantId) {
  const restaurant = menuData[restaurantId];
  if (!restaurant) return;
  document.getElementById("menu-title").textContent = restaurant.name;
  document.getElementById("menu-items").innerHTML = restaurant.items.map(([name, price], index) =>
    `<div class="menu-item"><span>${name} — ${Number(price).toLocaleString()} MMK</span><button type="button" data-action="add-item" data-id="${restaurantId}-${index}">Add</button></div>`
  ).join("");
  document.getElementById("restaurant-menu").hidden = false;
  document.getElementById("restaurants").hidden = true;
  document.getElementById("cart-items").textContent = demoCart.length ? demoCart.map(item => `${item.name} × ${item.quantity}`).join(", ") : "No items selected.";
  document.getElementById("restaurant-menu").scrollIntoView({ behavior: "smooth" });
}

function renderAdminRestaurants() {
  const list = document.getElementById("admin-restaurant-list");
  list.innerHTML = demoRestaurants.map((restaurant, index) =>
    `<article class="restaurant"><h3>${restaurant[0]}</h3><p>Owner: ${restaurant[1]}</p><p>${restaurant[2]}</p><button type="button" data-action="restaurant-detail" data-index="${index}">Detail</button></article>`
  ).join("");
  document.getElementById("restaurant-count").textContent = String(demoRestaurants.length);
}

function renderOwnerOrders() {
  const orders = [
    { name: "May Thiri", id: 4018, items: "Mohinga × 2, Tea Leaf Salad × 1", total: 9800, state: "Pending" },
    { name: "Ko Zaw", id: 4017, items: "Coconut Noodle Soup × 1", total: 4200, state: "Pending" }
  ];
  document.getElementById("pending-orders").innerHTML = orders.map(order =>
    `<article class="demo-order"><h3>${order.name} · Order #${order.id}</h3><p>${order.items}</p><p>Total Price: ${order.total.toLocaleString()} MMK</p><button type="button" data-action="confirm-order" data-id="${order.id}">Confirm</button></article>`
  ).join("");
  document.getElementById("pending-bookings").innerHTML =
    `<article class="demo-booking"><h3>Hnin Pwint · 12 guests</h3><p>Celebrate Date: Today, 6:00 PM</p><p>Birthday dinner, vegetarian options</p><button type="button" data-action="confirm-booking">Confirm Booking</button></article>`;
  document.getElementById("processing-orders").innerHTML =
    `<article class="demo-order"><h3>Order #4016 · Preparing</h3><p>Tea Leaf Salad × 2</p><button type="button" data-action="delivered">Delivered</button></article>`;
}

function renderOwnerMenu() {
  const initial = [
    ["Mohinga", 3500, "Breakfast"],
    ["Tea Leaf Salad", 2800, "Lunch"],
    ["Coconut Noodle Soup", 4200, "Lunch"]
  ];
  document.getElementById("owner-menu").innerHTML = initial.map(([name, price, category]) =>
    `<article class="demo-menu"><b>${name}</b> · ${category} · ${Number(price).toLocaleString()} MMK</article>`
  ).join("");
  document.getElementById("owner-promotions").innerHTML = demoPromotions.length
    ? demoPromotions.map(promotion => `<article class="demo-menu"><b>${promotion}</b> · Waiting for admin confirmation</article>`).join("")
    : "<p>No promotions from your restaurant yet.</p>";
}

function renderAds() {
  document.getElementById("ad-list").innerHTML = demoAds.map(ad => `<article class="demo-menu">${ad}</article>`).join("");
}

function openAdminSection(target) {
  document.querySelectorAll("#admin-view > section").forEach(section => {
    section.hidden = section.id !== target;
  });
}

document.addEventListener("click", event => {
  const viewLink = event.target.closest("[data-view]");
  if (viewLink) {
    event.preventDefault();
    showView(viewLink.dataset.view);
    return;
  }

  const login = event.target.closest("[data-login]");
  if (login) {
    document.getElementById("message").textContent = "";
    enterDemo(login.dataset.login);
    return;
  }

  const button = event.target.closest("[data-action]");
  if (!button) return;
  const { action, id, index, target } = button.dataset;

  if (action === "logout") {
    delete document.body.dataset.demoRole;
    showView("login");
  }
  else if (action === "about") notify("FOODIES'HUB helps UCSY members find canteen food and gives restaurants tools to manage orders, bookings, menus, and promotions.");
  else if (action === "restaurant") renderMenu(id);
  else if (action === "back-restaurants") {
    document.getElementById("restaurant-menu").hidden = true;
    document.getElementById("restaurants").hidden = false;
  } else if (action === "add-item") {
    const [restaurantId, itemIndex] = id.split("-");
    const [name, price] = menuData[restaurantId].items[Number(itemIndex)];
    const existing = demoCart.find(item => item.name === name);
    if (existing) existing.quantity += 1;
    else demoCart.push({ name, price, quantity: 1 });
    document.getElementById("cart-items").textContent = demoCart.map(item => `${item.name} × ${item.quantity}`).join(", ");
  } else if (action === "place-order") {
    if (!demoCart.length) return notify("Choose a menu item first.");
    demoCart.length = 0;
    document.getElementById("cart-items").textContent = "No items selected.";
    notify("Demo order placed. No real order was submitted.");
  } else if (action === "customer-booking") {
    showView("user-view");
    document.getElementById("customer-booking").hidden = false;
    document.getElementById("customer-feedback").hidden = true;
    document.getElementById("customer-booking").scrollIntoView({ behavior: "smooth" });
  } else if (action === "customer-feedback") {
    showView("user-view");
    document.getElementById("customer-feedback").hidden = false;
    document.getElementById("customer-booking").hidden = true;
    document.getElementById("customer-feedback").scrollIntoView({ behavior: "smooth" });
  } else if (action === "admin-section") {
    openAdminSection(target);
    document.getElementById(target).scrollIntoView({ behavior: "smooth" });
  } else if (action === "confirm-order") {
    button.textContent = "Confirmed";
    button.disabled = true;
  } else if (action === "confirm-booking") {
    button.textContent = "Booking Confirmed";
    button.disabled = true;
  } else if (action === "delivered") {
    button.closest(".demo-order").remove();
  } else if (action === "restaurant-detail") {
    openAdminSection("admin-restaurant-details");
    document.getElementById("admin-restaurant-details").scrollIntoView({ behavior: "smooth" });
  }
});

document.addEventListener("submit", event => {
  const form = event.target;
  if (!form.matches("form")) return;
  event.preventDefault();
  if (!form.reportValidity()) return;

  if (form.id === "login-form") {
    const name = form.elements.name.value.toLowerCase();
    enterDemo(name.includes("admin") ? "admin" : name.includes("owner") ? "owner" : "customer");
  } else if (form.id === "signup-form") {
    showView("login");
    notify("Demo sign-up complete. Use a demo account to continue.");
  } else if (form.dataset.form === "booking") {
    form.reset();
    notify("Demo booking request sent. No real booking was submitted.");
  } else if (form.dataset.form === "feedback") {
    form.reset();
    notify("Thanks for the demo feedback.");
  } else if (form.dataset.form === "owner-menu") {
    const data = new FormData(form);
    const item = document.createElement("article");
    item.className = "demo-menu";
    item.textContent = `${data.get("name")} · ${data.get("category")} · ${Number(data.get("price")).toLocaleString()} MMK`;
    document.getElementById("owner-menu").prepend(item);
    form.reset();
  } else if (form.dataset.form === "owner-promotion") {
    const data = new FormData(form);
    demoPromotions.push(data.get("header"));
    renderOwnerMenu();
    form.reset();
    notify("Demo promotion submitted for admin confirmation.");
  } else if (form.dataset.form === "owner-message") {
    form.reset();
    notify("Demo message sent to the admin.");
  } else if (form.dataset.form === "admin-restaurant") {
    const data = new FormData(form);
    demoRestaurants.push([data.get("name"), data.get("owner"), "New"]);
    renderAdminRestaurants();
    form.reset();
    notify("Restaurant added to the demo list.");
  } else if (form.dataset.form === "admin-ad") {
    const data = new FormData(form);
    demoAds.push(data.get("header"));
    renderAds();
    form.reset();
    notify("Advertisement added to the demo list.");
  }
});

renderAdminRestaurants();
renderOwnerOrders();
renderOwnerMenu();
renderAds();
