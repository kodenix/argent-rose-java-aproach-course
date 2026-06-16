# Behavior

Update inventory

input: Inventory => Product List
output: Inventory' 

# Small behaviors

- sellIn decrease by one 
- quality changes
  - increases by one when there are more than five days to sell the product.
  - increases by three when there are five days or less to sell the product.
  - drops to zero after the play.
- force invariant


P1: selling (6, inf), q: [0, 49] 
[( sellIn: 7, q: 40)] => [( sellIn: 6, q: 41)]
[( sellIn: 10, q: 0)] => [( sellIn: 9, q: 1)]

P2: selling (1, 6], Q [0, 47]
[( sellIn: 6, q: 40)] => [( sellIn: 5, q: 43)]
[( sellIn: 2, q: 30)] => [( sellIn: 1, q: 33)]

P3: selling (-inf,1], Q [0, 50]
[( sellIn: 0, q: 0)] => [( sellIn: -1, q: 0)]
[( sellIn: 1, q: 30)] => [( sellIn: 0, q: 0)]

P4: selling (1, inf) Q [0, 50] 
[( sellIn: 10, q: 50)] => [( sellIn: 9, q: 50)]
[( sellIn: 6, q: 47)] => [( sellIn: 5, q: 50)]

Example List

ZERO:
[] => []

ONE:
[( sellIn: 0, q: 0)] => [( sellIn: -1, q: 0)]