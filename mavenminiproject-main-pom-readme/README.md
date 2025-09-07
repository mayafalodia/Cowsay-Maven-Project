# README
## ✍️ Author
Maya Falodia

## 🌟 Goal 
The goal of Maven Mini project is to use Maven to create a program that uses Cowsay. 
A user should be able to run the command "java -jar FILENAME.jar input_text" to have their input_text printed to the 
console in Cowsay format (a text bubble containing user input above an animal from the Cowsay animal list).

## 📝 Steps
1. Create initial app using Maven archetype.
2. Add Cowsay dependency.
3. In main, code main methods from Cowsay.say.
3. Add Jar and Shade plugins to POM.xml file.
4. Run single command _java -jar FILENAME.jar input_text_.

## 🔧 Tools
Jar and shade plugins were used to create the executable jar and a Cowsay dependency was created using 
[Ricksbrown Cowsay Github](https://github.com/ricksbrown/cowsay?tab=readme-ov-file#as-a-java-library).

## 💡 Tips
* Ensure the correct java version is in POM.xml file.
* Make sure to regularily run maven clean, maven compile, and maven package/install.

## 📚 Resources
* https://www.geeksforgeeks.org/create-an-executable-jar-with-maven/
* https://medium.com/@python-javascript-php-html-css/creating-an-executable-jar-with-dependencies-using-maven-a5d17b907bd3
* https://maven.apache.org/plugins/maven-shade-plugin/examples/executable-jar.html
* https://dev.to/ayshriv/maven-made-simple-building-java-projects-with-ease-3197
* https://maven.apache.org/shared/maven-archiver/examples/classpath.html 
