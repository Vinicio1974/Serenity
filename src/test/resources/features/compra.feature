Feature: Flujo de compra en OpenCart
  Como usuario invitado
  Quiero poder comprar un producto
  Para completar una orden en línea

  Scenario: Comprar un producto como invitado
    Given que el usuario abre la página principal
    When agrega un producto al carrito
    And procede al checkout como invitado
    Then la orden debe completarse exitosamente
