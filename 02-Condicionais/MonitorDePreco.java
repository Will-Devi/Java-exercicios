import java.util.Scanner;

public class MonitorDePreco{

    public static void main(String[] args){
// Inicializa o Scanner para receber dados do usuário.
        Scanner sc= new Scanner(System.in);

        //mensagem de boas vindas padrão
        System.out.println("Welcome, deseja verificar o preço dos seus produtos"+
        " e fazer uma avaliação de como anda sua loja \n"  +
        "");
            //variaveis do arry 
        double [] valores = new double [5]; 
        String [] produtos = new String [5];

        //inicio do loop for para receber o nomes do produtos 
        for (int i = 0 ; i < produtos.length;i++){
        
            System.out.printf (" informe o nome do produto please??\n");

            String teste = sc.nextLine();

            while (teste.isBlank() || !teste.matches("[\\p{L} ]+")) {

                    System.out.println("Nome inválido! Digite apenas letras:");

                    teste = sc.nextLine();

            }           

            produtos[i] = teste;

            // inicio do  loop for e while para recebe os valores e verifica sua validade 

            //variavel que iniciara o while, receb o valor e checa ser é valido depois é transferida para valores
            double preco = 0.0;

            while (preco <= 0) {

                System.out.println("informe um Number pleaser ?? ");
                 
                    // Recebe o preço como texto para realizar a conversão.
                    String entrada = sc.nextLine();

                //trycatch de segunça para validar
                //try tenta convette o texto em numero 
                //catch captura a exceção caso a converção falhe 
                    try {
                        preco = Double.parseDouble(entrada);

                        if ( preco <=0 ){
                            System.out.println("O preço deve ser maior que zero !!\n");

                        }
                    } catch(NumberFormatException e){
                        System.out.println("Entrada inváliada! Digite um número.\n");
                    }
            }

            // após ser confirmada sua especificação o valor do preco sera repassado para a variavel valores 
            valores[i] = preco;
          
        }

   
            // for "i" primario passa pelos valores inseridos 
    for (int i = 0; i < valores.length - 1; i++){
        // for "j" secundario passa comparando os elementos vizinhos em cada indici 
        for ( int j = 0; j < valores.length -1 - i; j++ ){
            //if verificar qual é o menos valor e começa a troca 
            if(valores[j] > valores[j+1]){
            // Double temporario recebe o valor da subtração antes de repasa-lo 
            String guarda = produtos[j];
            double temporario = valores[j];
            // valor repassado é mandado para uma nova possição do indici [j+1]
            valores[j] = valores [j +1];
            produtos [j]= produtos[j + 1];
            // ??
            valores [j + 1]= temporario;
            produtos [j + 1] = guarda;
            
                }
   
            }
        }

        // Exibição somente depois da ordenação
            for (int p = 0; p < produtos.length; p++) {  
                  System.out.println(produtos[p] + " - " + valores[p]);
            }


           /*        LOOP DE REPETIÇÃO QUE MOSTRA A TROCA PARTE POR PARTE
           
           
           System.out.printf(" os produtos cadastrado são\n" + produtos[i] + ", \n" + 
            " com os preço de : \n" + valores[i] + "\n");
            for (int p =0 ; p < produtos.length; p++){

            System.out.printf(produtos[p]);
            System.out.println(valores[p]);
        }*/


    
    sc.close();
        
    }
}
