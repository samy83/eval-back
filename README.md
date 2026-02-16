# Introduction 
The java eval project, if you are here it's a good starting point.
Reading this file you should understand what you have to do. 

# Getting Started
The project is a SpringBoot project.
You need java 21 to have it run.

## Project hierarchy
There is 2 main package in the project :
 * lu.post.eval.entrypoint : It contains all code related to what is exposed and usable by a client of the backend. So here you should find the @RestController. The Controller defined here should implement generated class based on the __src/main/resources/java-eval-api.yaml__. The entrypoint's classes should use the __domain__ package to provide what the clients need.
 * lu.post.eval.domain : This package contains the business code of the backend. It uses BO (Business Object).

# Build
Use
```
mvn clean compile  
```

# Run
To run the project use 
```
mvn spring-boot:run
```


# Test 
A postman collection is provided in the _postman folder.
Very small unit test are existing...

# TODO
When implementing, we expect you will understand and follow the practice already in place in the backend. 

 * Add a new route __java-eval-api/persons/ages__ to this backend : It should return an object containing 3 fields :
   * The original count of persons in input as __countInput__
   * The final count of ages in output as __countOutput__
   * The ordered list of unique ages as __ages__ 
   * The complete expected body is provided in the __java-eval-api.yaml__ file
   * Input :
```json
[
  {
    "name": "toto",
    "age": 8
  },
  {
    "name": "tata",
    "age": 28
  },
  {
    "name": "titi",
    "age": 8
  },
]
```
 Should produce the output :
```json
{
  "countInput": 3,
  "countOutput": 2,
  "ages": [
    8, 28
  ]
}
```

## At the End
 *  Push the result of your work in a dedicated branch : eval/name-surname

