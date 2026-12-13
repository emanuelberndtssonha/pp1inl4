# Del A: Granskning av koden i `review/`

Gör del A **utan AI**. Checka in svaren innan du rättar koden.

Fyll i en rad per fel. "Symptom" är vad som syns när man kör `Demo` eller använder klassen. "Orsak" förklarar varför det blir så. "Rättning" beskriver hur du rättar felet.

| Nr | Fil och rad | Symptom | Orsak | Rättning |
|---|---|---|---|---|
| 1 | SmartPlug.java:44 och 49|plugs.contain(kettle) returnerar false efter turnOn()  |det föränderliga fältet on ingår i equals och hashcode, vilket ändrar hashcoden.  | basera enbart equals och hashcode på id.|
| 2 | Schedule.java:8|morning får samma element som evening när listan ändras efteråt|Konstruktorn sparar en direkt referens till plugIds utan att kopiera den. | Gör en kopia i konstruktorn med "plugIds = List.copyOf(plugIds)".|
| 3 | Usagereport.java:32|sameUsage returnerar false även fast det borde vara true |counts.get(a) == counts.get(b) jämför integer referenser istället för värden  | jämför med count(a) == count(b).|
| 4 | UsageReport.java:11| Kompilatorvarningar och osäker typomvandling i removeUnused| Raw types List och ArrayList) används utan typparameter.| Ange typparameter: `List<SmartPlug>` och `new ArrayList<>()`.|
| 5 | UsageReport.java:36| `ConcurrentModificationException` vid körning av `removeUnused()`| Element tas bort direkt ur listan samtidigt som den itereras med en for each loop.| Ersätt loopen med plugs.removeIf(plug -> count(plug.getId()) == 0).|

## Hur hittade du felen?
1-3 kollade jag på utskriften från demo vilket inte stämde överrens med den förväntade utskriften. för 4 så kollade jag i filen usagereport där intelij förklarade vad som var fel genom att markera det som var fel med gult och därefter skriva ut vad som var fel efter att jag "hoverade" med musen.
5 kollade jag på vad exeption in thread sade alltså varningarna från kompilatiorn.

(Några meningar: körde du `Demo`, läste du varningarna från kompilatorn, skrev du egna tester?)
