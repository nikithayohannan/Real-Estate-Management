<script src="https://cdn.jsdelivr.net/npm/sockjs-client/dist/sockjs.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/stompjs/lib/stomp.min.js"></script>
<script>
  const socket = new SockJS('http://localhost:8080/ws');
  const client = Stomp.over(socket);

  client.connect({ Authorization: 'Bearer <your‑jwt>' }, frame => {
    console.log('STOMP connected:', frame);
    client.subscribe('/user/queue/messages', msg => console.log('Received:', msg.body));
    client.send('/app/chat/send', {}, JSON.stringify({
      recipientId: 2,
      recipientUsername: 'agent2',
      content: 'Hello!'
    }));
  }, err => console.error('STOMP error', err));
</script>
