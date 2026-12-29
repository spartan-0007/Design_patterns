# Strategy Design Pattern

## Definition

Strategy is a behavioural design pattern that defines a family of algorithms, puts each one in its own class, and makes them interchangeable. The code using them can switch between algorithms without changing itself.

## Parts

| Part | Role | Payment example |
|---|---|---|
| Strategy | The common interface | `PaymentStrategy` |
| Concrete strategy | One way of doing the job | `UpiPayment`, `CardPayment` |
| Context | Uses a strategy through the interface | `Checkout` |

In the short `PaymentDemo`, the `checkout` method plays the role of the context.

## UML diagrams

### General structure

```mermaid
classDiagram
    class Context {
        -Strategy strategy
        +execute()
    }
    class Strategy {
        <<interface>>
        +algorithm()
    }
    Context o--> Strategy
    Strategy <|.. ConcreteStrategyA
    Strategy <|.. ConcreteStrategyB
```

### Robot example

```mermaid
classDiagram
    class Robot {
        <<abstract>>
        #WalkableRobot walkBehavior
        #TalkableRobot talkBehavior
        #FlyableRobot flyBehavior
        +walk()
        +talk()
        +fly()
        +projection()*
    }
    class WalkableRobot {
        <<interface>>
        +walk()
    }
    class TalkableRobot {
        <<interface>>
        +talk()
    }
    class FlyableRobot {
        <<interface>>
        +fly()
    }
    Robot <|-- CompanionRobot
    Robot <|-- WorkerRobot
    Robot o--> WalkableRobot
    Robot o--> TalkableRobot
    Robot o--> FlyableRobot
    WalkableRobot <|.. NormalWalk
    WalkableRobot <|.. NoWalk
    TalkableRobot <|.. NormalTalk
    TalkableRobot <|.. NoTalk
    FlyableRobot <|.. NormalFly
    FlyableRobot <|.. NoFly
```

## Examples

These are simplified illustrations, not the actual code of any company.

| File | What varies | Strategies |
|---|---|---|
| `PaymentDemo.java` | How the customer pays | UPI, card, cash on delivery |
| `DeliveryFeeDemo.java` | Delivery charge | Standard, rain, surge |
| `DiscountDemo.java` | Price reduction | Percentage, flat, buy one get one, bank offer |
| `ProductSortingDemo.java` | Product order | Price low to high, top rated |
| `DeliveryAssignmentDemo.java` | Which rider gets an order | Nearest, least busy, highest rated |
| `RideFareDemo.java` | Ride price | Normal, peak, airport, rental |
| `RouteDemo.java` | Travel time | Car, bike, walking, public transport |
| `NotificationDemo.java` | How a message is sent | SMS, email, push, WhatsApp |

### Payment (`PaymentDemo`)

A checkout must collect money in different ways. `UpiPayment`, `CardPayment` and `CashOnDelivery` implement `PaymentStrategy`, and `checkout` calls `pay` without knowing which one it got. Net banking would be one more class.

### Delivery fee (`DeliveryFeeDemo`)

The charge depends on conditions such as rain or demand. `StandardFee`, `RainFee` and `SurgeFee` each hold one rule, and `Cart` adds the result to the cart value. A new festival fee would not change `Cart`.

### Discounts (`DiscountDemo`)

Sales and coupons reduce the price in different ways. `PercentageOff`, `FlatOff`, `BuyOneGetOne` and `BankOffer` all take a price and quantity, so they can be swapped and compared easily.

### Product sorting (`ProductSortingDemo`)

Shoppers choose how results are ordered. `PriceLowToHigh` and `TopRated` each supply a `Comparator`, and the same sorting code uses either one. Java's `Comparator` is itself a strategy.

### Delivery partner assignment (`DeliveryAssignmentDemo`)

The best rider depends on what matters at that moment. `NearestRider`, `LeastBusyRider` and `HighestRatedRider` pick differently, and `Dispatcher` can switch between them while running.

### Ride fare (`RideFareDemo`)

Price rules differ by time and trip type. `NormalFare`, `PeakFare`, `AirportFare` and `RentalFare` keep each calculation separate, so changing peak pricing leaves the others untouched.

### Route finding (`RouteDemo`)

Travel time depends on the mode. `CarRoute`, `BikeRoute`, `WalkingRoute` and `TransitRoute` share one method. A real map application would use different path-finding rules, not only different speeds.

### Notifications (`NotificationDemo`)

The same message can go by SMS, email, push or WhatsApp. Each channel is its own class, and the demo sends through all of them in a loop, as it might for a user who enabled every channel.

### Robot example (`StrategyDesignPattern`)

A robot has three independent behaviours: walking, talking and flying. Each has its own interface and implementations (`NormalWalk` / `NoWalk`, `NormalTalk` / `NoTalk`, `NormalFly` / `NoFly`). `CompanionRobot` and `WorkerRobot` receive their behaviours through the constructor, which avoids a subclass for every combination.

Possible improvements: rename the interfaces to `WalkBehavior`, `TalkBehavior` and `FlyBehavior`, make the fields private, and add setters to change behaviour at runtime.

## When to use it

- There are several ways to do the same job.
- The choice is made while the program runs.
- A growing `if-else` or `switch` chain selects the behaviour.

## Benefits and drawbacks

**Benefits:** new behaviour can be added as a new class, each strategy can be tested on its own, and composition replaces deep inheritance.

**Drawbacks:** there are more classes, and the caller has to know which strategy to choose. A plain `if` is enough for two simple cases that rarely change.