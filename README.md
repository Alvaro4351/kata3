# Kata 3 - HTTP client and JSON

## Goal

This program asks a web service for the drivers of a Formula 1 session, groups them by team and saves the result in a JSON file.

The point of the kata is to use Java's `HttpClient` and Gson while keeping the HTTP communication, the transformation of the data and the writing of the result separate.

## How to build and run

1. Clone the repository and open the folder in IntelliJ IDEA. It is a Maven project, so IntelliJ imports it automatically.
2. Make sure the project uses JDK 21 (File > Project Structure > Project > SDK).
3. Run the `Main` class with the green Run button.

The result is saved in `summary.json`, in the project root.

To use a different URL, write it in Run > Edit Configurations > Program arguments. Without arguments, the program uses the OpenF1 URL shown below.

If Maven is installed, it can also be run from a terminal:

```
mvn compile exec:java "-Dexec.mainClass=software.ulpgc.katas.Main"
```

## Dependencies and JDK version

- JDK 21
- Maven
- Gson 2.14.0

## Structure and main classes

- `domain`: the data (`Driver`, `TeamLineup`, `GridSummary`) and `TeamSummarizer`, which groups the drivers by team. It knows nothing about HTTP or JSON.
- `ports`: what the program needs from outside. `DriverReader` gets the drivers and `SummaryWriter` saves the summary. `ServiceException` is the general error of the service.
- `adapters`: how it is done.
  - `HttpJsonSource` makes the GET request, with a timeout of 10 seconds, and checks the status code.
  - `GsonDriverDeserializer` turns the JSON into `DriverDTO` objects and then into `Driver` objects.
  - `JsonDriverReader` joins the two classes above.
  - `JsonSummaryWriter` writes the summary as JSON in UTF-8.
- `adapters.exception`: one exception for each kind of error (connection, HTTP status and invalid JSON).
- `Main`: creates the objects, connects them and shows the errors.

## Web service

The data comes from [OpenF1](https://openf1.org), which does not need a key for past sessions:

```
GET https://api.openf1.org/v1/drivers?session_key=9158
```

It answers with a list of drivers. Only these fields are used, and all of them are required:

| Field | Meaning |
|---|---|
| `full_name` | Name of the driver |
| `name_acronym` | Three-letter acronym |
| `team_name` | Name of the team |

Example of input (`example/drivers.json`):

```json
[
  {
    "driver_number": 1,
    "full_name": "Max VERSTAPPEN",
    "name_acronym": "VER",
    "team_name": "Red Bull Racing"
  },
  {
    "driver_number": 16,
    "full_name": "Charles LECLERC",
    "name_acronym": "LEC",
    "team_name": "Ferrari"
  },
  {
    "driver_number": 55,
    "full_name": "Carlos SAINZ",
    "name_acronym": "SAI",
    "team_name": "Ferrari"
  }
]
```

Generated file (`summary.json`):

```json
{
  "totalDrivers": 3,
  "teams": [
    {
      "team": "Ferrari",
      "drivers": [
        "Charles LECLERC",
        "Carlos SAINZ"
      ]
    },
    {
      "team": "Red Bull Racing",
      "drivers": [
        "Max VERSTAPPEN"
      ]
    }
  ]
}
```

## How to repeat the checks

The `example` folder has a known response and an invalid one. To serve them, open a terminal in the project root and start the small web server included in the JDK (it is in its `bin` folder):

```
jwebserver -p 8000
```

Then run `Main` with each of the arguments of the table below.

## Verification

The program was tested manually with these cases:

| Argument | Result |
|---|---|
| `http://localhost:8000/example/drivers.json` | `summary.json` is the same as the example above |
| `http://localhost:8000/example/nothing.json` | `HTTP error: the service answered with status 404` |
| `http://localhost:8000/example/invalid.json` | `Invalid JSON: the response is not a list of drivers` |
| `http://localhost:8000/example/drivers.json`, with the server stopped | `Connection error: could not reach http://localhost:8000/example/drivers.json` |
| `hello` | `Invalid URL: URI with undefined scheme` |
| No argument (OpenF1) | 20 drivers in 10 teams |

## Video

https://youtu.be/YIBbiTzO_1g

## How the kata was repeated

The kata was done three times, each time from scratch in its own branch, starting from the same base. Only a small detail changed:

- `repetition-1`: shows the full name of the drivers.
- `repetition-2`: shows the acronym instead of the name. Only `TeamSummarizer` had to change.
- `repetition-3`: shows the full name again, and the URL can be passed as an argument. Only `Main` had to change.

The third repetition is the final version and is merged into `master`.
