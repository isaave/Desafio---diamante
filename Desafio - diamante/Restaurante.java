import java.util.*;

public class Restaurante {

    public static double calcularTotal(double preco, int quantidade) {
        return preco * quantidade;
    }

    public static double calcularDesconto(double total, int formaPagamento) {
        if (formaPagamento == 1) {
            return total * 0.90;
        } else if (formaPagamento == 3) {
            return total * 0.95;
        } else {
            return total;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cardápio: \n1 - Hambúrguer: 18.00 \n2 - Pizza: 25.00 \n3 - Batata frita: 12.00 \n4 - Refrigerante: 8.00 \n5 - Milkshake: 15.00");

        System.out.println("Qual o código do alimento?");
        int codigoProduto = scanner.nextInt();

        System.out.print("Digite a quantidade: ");
        int quantidade = scanner.nextInt();

        double precoUnitario = 0;
        String nomeProduto = "";

        switch (codigoProduto) {
            case 1: 
                nomeProduto = "Hambúrguer"; 
                precoUnitario = 18.00; 
                break;
            case 2: 
                nomeProduto = "Pizza"; 
                precoUnitario = 25.00; 
                break;
            case 3: 
                nomeProduto = "Batata frita"; 
                precoUnitario = 12.00; 
                break;
            case 4: 
                nomeProduto = "Refrigerante"; 
                precoUnitario = 8.00;
                break;
            case 5: 
                nomeProduto = "Milkshake"; 
                precoUnitario = 15.00; 
                break;
            default:
                System.out.println("Código de produto inválido!");
                return;
        }

        double valorTotalBruto = calcularTotal(precoUnitario, quantidade);

        System.out.println("Formas de pagamento: \n1 - Dinheiro \n2 - Cartão \n3 - Pix");
        int formaPagamento = scanner.nextInt();
        String nomePagamento = "";

        switch (formaPagamento) {
            case 1: 
                nomePagamento = "Dinheiro"; 
                break;
            case 2: 
                nomePagamento = "Cartão"; 
                break;
            case 3: 
                nomePagamento = "Pix";
                break;
            default: 
            nomePagamento = "Não identificado"; 
            break;
        }

        double valorComDesconto = calcularDesconto(valorTotalBruto, formaPagamento);

        double taxaEntrega = 0;
        if (valorComDesconto < 40) {
            taxaEntrega = 8.0;
        }

        double valorFinal = valorComDesconto + taxaEntrega;


        System.out.println("Produto escolhido: " + nomeProduto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor unitário: " + precoUnitario);
        System.out.println("Total do pedido: " + valorTotalBruto);
        System.out.println("Forma de pagamento: " + nomePagamento);
        System.out.println("Total com desconto: " + valorComDesconto);
        System.out.println("Taxa de entrega: " + taxaEntrega);
        System.out.println("Valor final do pedido: " + valorFinal);
        
        scanner.close();
    }
}
