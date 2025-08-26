package com.example.cashcard;

record CashCard(Long id, Double amount) {
    
}


// @GetMapping("/{requestedId}")
// private ResponseEntity<CashCard> findById() {
//    CashCard cashCard = new CashCard(99L, 123.45);
//    return ResponseEntity.ok(cashCard);


// DocumentContext documentContext = JsonPath.parse(response.getBody());
// Number id = documentContext.read("$.id");
// assertThat(id).isEqualTo(99);

// Double amount = documentContext.read("$.amount");
// assertThat(amount).isEqualTo(123.45);