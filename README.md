## RemoteConfig no Firebase

<p>
O RemoteConfig permite alterar o comportamento ou aparência de um aplicativo sem que seja necessário lançar uma atualização na PlayStore. Basta definir parâmetros no console do Firebase e o app busca esses valores em tempo real.
Por exemplo, você pode mudar o texto de um botão, escolher mostrar um botão apenas para alguns usuários - exatamente o exemplo que escolhi fazer; pode habilitar / desabilitar uma função, etc. Isso é útil para testes A / B, promoções
temporárias ou ajustes rápidos sem enviar uma nova versão do aplicativo.
</p>
<p>
No exemplo, criei dois botões, um para login com Google e um para login com Facebook. No Firebase, adicionei uma validação para que exibisse os dois botões para 50% dos usuários, então aqui na imagem está o grupo de usuários que não tem a exibição do
botão de login com Facbook.
</p>
<p>
Para que você consiga executar o projeto, além de clonar o repositório, você vai precisar configurar o Firebase no seu Android Studio. O passo é passo é simples, mas um pouco longo, então, caso não saiba como fazer, sugiro aqui que busque
no Google, digitando: como configurar o remoteconfig do firebase no android studio... irão aparecer várias opções bastante didáticas e você poderá escolher a que mais te agradar.
</p>

### Imagem do app em execução

<img width="300" height="650" alt="image" src="https://github.com/user-attachments/assets/45c82b0b-f937-4dd6-9581-be41a1f28678" />

