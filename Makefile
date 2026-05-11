all: Compilateur.class

Compilateur.class: Compilateur.java AST/*.java
	javac AST/*.java Compilateur.java

Compilateur.java: Compilateur.jj
	javacc Compilateur.jj

run: Compilateur.class
	java Compilateur

clean:
	rm -f *.class AST/*.class Compilateur.java CompilateurConstants.java CompilateurTokenManager.java ParseException.java Token.java TokenMgrError.java SimpleCharStream.java JavaCharStream.java test*.jsm
