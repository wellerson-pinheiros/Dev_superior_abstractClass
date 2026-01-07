# Projeto: Cálculo de Impostos para Pessoa Física e Jurídica

Este projeto tem como objetivo implementar um sistema de cálculo de impostos para diferentes tipos de pessoas (física e jurídica), utilizando os conceitos de **herança**, **reaproveitamento de código** e **polimorfismo**. O cálculo de impostos é realizado de maneira diferenciada para cada tipo de pessoa, de acordo com suas características.

## Estrutura do Projeto

A estrutura do projeto é baseada na criação de uma **classe abstrata** chamada `Pessoa`, que define o método abstrato `calcularTaxa()`. As classes concretas `PessoaFisica` e `PessoaJuridica` estendem a classe `Pessoa` e implementam a lógica específica de cálculo de imposto para cada tipo de pessoa.

### Classe Abstrata `Pessoa`

A classe `Pessoa` serve como a classe base para os tipos de pessoas, fornecendo uma interface comum para o cálculo de impostos. O método `calcularTaxa()` é declarado como **abstrato**, ou seja, ele não contém implementação na classe base, mas deve ser implementado nas subclasses.

```java
public abstract class Pessoa {
    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Método abstrato que será implementado pelas subclasses
    public abstract double calcularTaxa();
}

```

# Conceitos Abordados
## Herança

A herança permite que as classes PessoaFisica e PessoaJuridica compartilhem uma estrutura comum da classe base Pessoa, reaproveitando o código da classe Pessoa (como o nome) sem a necessidade de reimplementá-lo. Dessa forma, o código fica mais organizado e fácil de manter.

## Reaproveitamento de Código

Ao utilizar herança, conseguimos reaproveitar o código da classe base (Pessoa) nas classes derivadas (PessoaFisica e PessoaJuridica). O método calcularTaxa() é reusado em ambas as classes, mas com a implementação específica para cada tipo de pessoa, o que melhora a eficiência e organização do código.

## Polimorfismo

O conceito de polimorfismo é fundamental neste projeto. O polimorfismo permite que você trate objetos de tipos diferentes (Pessoa Física e Pessoa Jurídica) de forma uniforme, sem precisar saber qual tipo específico de pessoa está sendo manipulado. Por exemplo, podemos ter um método que aceita um parâmetro do tipo Pessoa e chamar calcularTaxa() em diferentes objetos, cada um com seu próprio cálculo de imposto.

# Conclusão

Este projeto ilustra o uso de herança, reaproveitamento de código e polimorfismo para resolver problemas de forma eficiente e escalável. Através da criação de uma estrutura comum com uma classe abstrata, conseguimos implementar lógicas diferentes para cada tipo de pessoa, mantendo o código limpo e de fácil manutenção. Esses conceitos são essenciais para o desenvolvimento de sistemas orientados a objetos, permitindo que o código seja reutilizado e que o sistema seja flexível para adicionar novas funcionalidades no futuro.
