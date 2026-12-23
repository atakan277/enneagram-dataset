
// Animation trigger
document.addEventListener('DOMContentLoaded', function(){
  var trigger = new ScrollTrigger();
  GetLocalizedPrices();
});

// Fixed header

var header = document.getElementById("header");

if (header) { // Check if header element is successfully selected
    window.addEventListener('scroll', () => { // Attach listener to window
        if (window.scrollY > 50) { // Use window.scrollY to detect scroll position
            header.classList.add("scroll-scale");
            console.log('scroll captured add');
        } else {
            header.classList.remove("scroll-scale");
            console.log('scroll captured remove');
        }
    });
} else {
    console.log("Header element not found");
}

// Buying functions ------------------------------------------------------------------

        // update product amount in cart

        var cartCounters = document.querySelectorAll('.cart-counter');

        cartCounters.forEach(function(cartCounter) {
            var minusBtn = cartCounter.querySelector('.minus-btn');
            var plusBtn = cartCounter.querySelector('.plus-btn');
            var counter = cartCounter.querySelector('.counter');

            minusBtn.onclick = function() {
                var currentValue = parseInt(counter.value, 10) || 0;
                if (currentValue > 0) {
                    counter.value = currentValue - 1;
                }
            }

            plusBtn.onclick = function() {
                var currentValue = parseInt(counter.value, 10) || 0;
                counter.value = currentValue + 1;
            }
        });


        // mobile

        var menu = document.querySelector("#mobile-menu");
        var desktopCart = document.querySelector('#desktop-cart-view');
        
        function mobileMenu() {
            toggleMenu(menu);
        }
        
        function desktopCartMenu() {
            toggleCart(desktopCart);
        }
        
        function toggleMenu(menuElement) {
            if (menuElement.classList.contains("d-none")) {
                menuElement.classList.add("d-block");
                menuElement.classList.remove("d-none");
            } else {
                menuElement.classList.add("d-none");
                menuElement.classList.remove("d-block");
            }
        }
        
        function toggleCart(cart) {
            toggleMenu(cart); // Reuse the toggleMenu function for the cart as well
        }
        
        document.addEventListener('click', function(event) {
            if (event.target.closest('.dropdown-toggle') || event.target.closest('.mobile-toggle') || event.target.closest('.hamburger') || event.target.closest('.close-cart') || desktopCart.contains(event.target) ||  menu.contains(event.target)) {
                return;
            }
        
            // If the click was outside, hide both carts and the menu
            desktopCart.classList.add("d-none");
            desktopCart.classList.remove("d-block");
            menu.classList.add("d-none");
            menu.classList.remove("d-block");
        });
        


// Expand report features

const elementsClicked = document.querySelectorAll(".what-included");

elementsClicked.forEach((elementClicked, index) => {
  elementClicked.addEventListener("click", () => {
    const elementYouWantToShow = elementClicked.nextElementSibling;
    if (elementYouWantToShow.classList.contains("show-included")) {
      elementYouWantToShow.classList.toggle("d-none");
      //elementYouWantToShow.classList.toggle("show-sm");
    }
  });
});


// iEQ9 Wheel

const anchors = document.querySelectorAll('.types-container li a');
const textDivs = document.querySelectorAll('.type-text > div');

for (let i = 0; i < anchors.length; i++) {
  const anchor = anchors[i];
  anchor.addEventListener('click', function() {
    for (let j = 0; j < textDivs.length; j++) {
      const textDiv = textDivs[j];
      const isTextDivVisible = textDiv.classList.contains(`type-${i + 1}-text`);

      // Toggle for text divs
      textDiv.classList.toggle('d-none', !isTextDivVisible);

      // Toggle for images
      const imageId = `type-img-${j + 1}`;
      const image = document.getElementById(imageId);
      
      if (image) {
        const isImageVisible = (j + 1) === (i + 1);
        image.classList.toggle('d-none', !isImageVisible);
      }
    }
  });
}

// Price update per region and currency
// added eventlister to top of page


async function GetLocalizedPrices() {
  const currency = await getClientCurrency();

  const url = "https://ieq9.com/api/Price/GetProductPriceList";
  const response = await fetch(url);
  if (response.ok) {
      const data = await response.json();
      const prices = data.priceList;
      const currencyProducts = prices.filter(el => el.currencyCode === currency);
      const isProductsExistsInCurrency = currencyProducts.length > 2;
      if (isProductsExistsInCurrency) {
          const stdReportPrice = currencyProducts.find(el => el.productName === "iEQ9 Individual Standard").price;
          const proReportPrice = currencyProducts.find(el => el.productName === "iEQ9 Individual Professional").price;
          const coupleReportPrice = currencyProducts.find(el => el.productName === "iEQ9 Couple Report").price;
          let upgradeReportPrice = 0;
          if (currencyProducts.some(el => el.productName === "iEQ9 Upgrade Standard To Professional")) {
              upgradeReportPrice = currencyProducts.find(el => el.productName === "iEQ9 Upgrade Standard To Professional").price;
          }
          const standardPriceElement = document.querySelectorAll('[data-value-id="ind_std_price"]');
          if (standardPriceElement.length > 0) {
              for (let i = 0; i < standardPriceElement.length; i++) {
                  standardPriceElement[i].innerText = `${currency} ${stdReportPrice}`;
              }
          }
          const proPriceElement = document.querySelectorAll('[data-value-id="ind_pro_price"]');
          if (proPriceElement.length > 0) {
              for (let i = 0; i < proPriceElement.length; i++) {
                  proPriceElement[i].innerText = `${currency} ${proReportPrice}`;
              }
          }
          const couplePriceElement = document.querySelectorAll('[data-value-id="couple_price"]');
          if (couplePriceElement.length > 0) {

              for (let i = 0; i < couplePriceElement.length; i++) {
                  couplePriceElement[i].innerText = `${currency} ${coupleReportPrice}`;
              }
          }
          if (upgradeReportPrice > 0) {
              const upgradePriceElement = document.querySelectorAll('[data-value-id="ind_std_upg_price"]');
              if (upgradePriceElement.length > 0) {
                  for (let i = 0; i < upgradePriceElement.length; i++) {
                      upgradePriceElement[i].innerText = `${currency} ${upgradeReportPrice}`;
                  }
              }
          }
      }
  }
}



async function getClientCurrency() {
    let currency = localStorage.getItem("currencyCode");
    if (currency) {
        return currency;
    } else {
        const ipStackUrl = "https://api.ipstack.com/check?access_key=ee900005d272ef2e88687b75706ca0cf";
        const response = await fetch(ipStackUrl);
        try {
            if (response.ok) {
                const data = await response.json();
                currency = data.currency.code;
                localStorage.setItem("currencyCode", currency);
                return currency;
            } else {
                const geoapifyPath = "https://api.geoapify.com/v1/ipinfo?apiKey=b614b6e8742c47bf9935d23776eb4731";
                const geoapifyResponse = await fetch(geoapifyPath);
                const data = await geoapifyResponse.json();
                currency = data.country.currency;
                localStorage.setItem("currencyCode", currency);
                return currency;
            }
        }
        catch (err) {
            const geoapifyPath = "https://api.geoapify.com/v1/ipinfo?apiKey=b614b6e8742c47bf9935d23776eb4731";
            const geoapifyResponse = await fetch(geoapifyPath);
            const data = await geoapifyResponse.json();
            currency = data.country.currency;
            localStorage.setItem("currencyCode", currency);
            return currency;
        }
    }
}

// Modals

var openModalLinks = document.querySelectorAll('.open-modal-link');
openModalLinks.forEach((link) => {
  link.addEventListener('click', function(event) {
    event.preventDefault();
    
    // Get the ID of the modal from the link's href
    var modalId = this.getAttribute('href').slice(1);
    
    // Get the modal with the corresponding ID
    var modal = document.getElementById(modalId);
    
    // Add the 'active' class to the modal
    modal.classList.add('active');
  });
});

// Get all modal overlays
var modalOverlays = document.querySelectorAll('.modal-overlay, .close-view');
modalOverlays.forEach((overlay) => {
  overlay.addEventListener('click', function(event) {
    event.preventDefault();

    // Get the closest ancestor with the class 'modal'
    var modal = this.closest('.modal');

    // Remove the 'active' class from the modal
    if (modal) {
        modal.classList.remove('active');
    }
  });
});


// Youtube load on use in Modal
let modals = document.querySelectorAll('.video-modal');
for (let modal of modals) {
    let id = modal.querySelector('[data-youtube]').getAttribute('data-youtube');
    let player = `<iframe class="modal-video" width="560" height="315" src="https://www.youtube.com/embed/${id}?autoplay=1&origin=https://www.integrative9.com&rel=0" title="YouTube video player" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" allowfullscreen style="width: 100%;aspect-ratio: 16/9;"></iframe>`;

    // Listen to the click event of the open modal links
    document.querySelector(`a[href="#${modal.id}"]`).addEventListener('click', function(event) {
        event.preventDefault();
        modal.querySelector('[data-youtube]').innerHTML = player;
    });

    // Listen to the click event of the modal close buttons
    let closeButtons = modal.querySelectorAll('.close-view, .modal-overlay');
    for (let closeButton of closeButtons) {
        closeButton.addEventListener('click', function(event) {
            event.preventDefault();
            modal.querySelector('[data-youtube]').innerHTML = '';
        });
    }
}






