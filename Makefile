all: Compilateur.class

Compilateur.class: Compilateur.java
	javac Compilateur.java

Compilateur.java: Compilateur.jj
	javacc Compilateur.jj

run: Compilateur.class
	java Compilateur

clean:
	rm -f *.class Compilateur.java CompilateurConstants.java CompilateurTokenManager.java ParseException.java Token.java TokenMgrError.java SimpleCharStream.java JavaCharStream.java test*.js
