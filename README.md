## Programacao-Orientada-a-Objetos-Lista07
 Lista de Exercícios - Programação Orientada a Objetos:

# Exercícios Teóricos:

1.

Throwable: A superclasse que estende todos os erros e exceções na linguagem Java. Representa qualquer situação que possa ser lançada e capturada durante a execução de um programa. Apenas instâncias dessa classe ou de suas subclasses podem ser lançadas pela Java Virtual Machine ou por meio de throw.
A hierarquia de classes de exceção em Java começa com a classe Throwable, sendo a raiz de todas as exceções e erros. Suas subclasses diretas são exception e error.

Exception: Representa situações que podem ocorrer durante a execução de um programa, geralmente, podem ser previstas e tratadas. Suas subclasses incluem exceções verificadas (checked exceptions), que exigem tratamento por meio de blocos try-catch ou declaração com throws, e exceções não verificadas (unchecked exceptions), que não possuem essa obrigatoriedade. As exceções dessa classe geralmente estão relacionadas a problemas que podem ser tratados ou contornados durante a execução do programa, permitindo que ele continue funcionando adequadamente.

RuntimeException: Sendo uma excesão não verificada (unchecked exception), indica que o código está com problemas, na maioria dos casos sendo necessário apenas uma correção do código, não um tratamento (try-catchs ou throw). Geralmente ocorrem devido a erros na lógica ou implementação do código.

Error: Sendo uma subclasse direta de throwable e representa problemas graves que ocorrem durante a execução de um programa, geralmente relacionados ao funcionamento da Java Virtual Machine (JVM) ou ao ambiente de execução. Diferente das exceções da classe Exception, os erros dessa classe geralmente não podem ser tratados ou corrigidos diretamente pelo programa. Eles indicam situações críticas que, na maioria dos casos, estão fora do controle do desenvolvedor e podem comprometer o funcionamento da aplicação. Não é obrigatório tratar ou declarar esses erros com try-catch ou throws, pois são considerados exceções não verificadas (unchecked).

---
2.

O try-with-resources é um recurso introduzido no Java 7 que permite gerenciar recursos automaticamente, garantindo que eles sejam fechados ao final da execução do bloco try, mesmo que ocorra alguma exceção. Sendo utilizado quando trabalhamos com recursos que precisam ser liberados após o uso, como arquivos, conexões com bancos de dados e fluxos de entrada e saída.

Para utilizar o try-with-resources, a classe do recurso deve implementar uma das seguintes interfaces:
   AutoCloseable: define o método close(), permitindo o fechamento automático do recurso.
   Closeable: estende AutoCloseable e é utilizada principalmente para recursos de entrada e saída (I/O).

Qualquer classe que implemente AutoCloseable, direta ou indiretamente, é compatível com esse recurso.

---
3.

O multi-catch permite tratar diferentes tipos de exceções em um único bloco catch, evitando a repetição de código. Antes desse recurso, era necessário criar um bloco catch separado para cada tipo de exceção. Os tipos de exceção utilizados no multi-catch não podem ter relação de herança entre si. Ou seja, um tipo não pode ser subclasse do outro.
Outro cuidado importante é que a variável utilizada no multi-catch é implicitamente final, portanto, não pode receber um novo valor dentro do bloco.



