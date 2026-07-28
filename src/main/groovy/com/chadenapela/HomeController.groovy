package com.chadenapela

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ModelAttribute
import jakarta.annotation.PostConstruct
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Controller
class HomeController {

    @Autowired
    GiftRepository giftRepository

    @Autowired
    RsvpRepository rsvpRepository

    // Carga inicial separada entre Presentes Físicos e Cotas MB WAY
    @PostConstruct
    void initData() {
        if (giftRepository.count() == 0) {
            giftRepository.saveAll([
                    // --- PRESENTES FÍSICOS (IMAGENS REAIS DOS PRODUTOS) ---
                    new Gift(name: "Jogo de Panelas Antiaderente", description: "Cores preferidas: Bege, Preto ou Inox.", imageUrl: "https://images.unsplash.com/photo-1584992236310-6edddc08acff?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cafeteira Espresso", description: "Para maquiarmos o cansaço com café fresco.", imageUrl: "https://images.unsplash.com/photo-1517668808822-9ebb02f2a0e6?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Fritadeira Air Fryer", description: "Essencial para receitas práticas e sem sujeira.", imageUrl: "https://images.unsplash.com/photo-1585515320310-259814833e62?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Aparelho de Jantar 20 Peças", description: "Pratos elegantes para nossas refeições.", imageUrl: "https://images.unsplash.com/photo-1610701596007-11502861dcfa?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Liquidificador de Alta Potência", description: "Para vitaminas e sucos no dia a dia.", imageUrl: "https://images.unsplash.com/photo-1570222094114-d054a817e56b?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Jogo de Toalhas Macias", description: "Conforto pós-banho em tons neutros.", imageUrl: "https://images.unsplash.com/photo-1616627547584-bf28cee262db?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Faqueiro Inox 42 Peças", description: "Talheres completos para receber visitas.", imageUrl: "https://images.unsplash.com/photo-1584345604325-f5091269a0d1?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Tábua de Queijos e Frios", description: "Para as noites de petiscos em casa.", imageUrl: "https://images.unsplash.com/photo-1606851094655-b2593a9af63f?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Jogo de Lençóis 400 Fios", description: "Cama macia e bem arrumada.", imageUrl: "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Aspirador de Pó Robô", description: "Para manter a casa limpa com praticidade.", imageUrl: "https://images.unsplash.com/photo-1558317374-067fb5f30001?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Batedeira Planetária", description: "Para bolos e pães caseiros.", imageUrl: "https://images.unsplash.com/photo-1590794056226-79ef3a8147e1?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Kit de Potes Herméticos", description: "Para organizar a despensa perfeitamente.", imageUrl: "https://images.unsplash.com/photo-1584269600464-37b1b58a9fe7?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Panela de Pressão Elétrica", description: "Praticidade e segurança na cozinha.", imageUrl: "https://images.unsplash.com/photo-1544025162-d76694265947?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Sanduicheira e Grill Inox", description: "Para tostas e grelhados rápidos.", imageUrl: "https://images.unsplash.com/photo-1528735602780-2552fd46c7af?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Torradeira de Pão em Inox", description: "Para pequenos-almoços crocantes.", imageUrl: "https://images.unsplash.com/photo-1583608205776-bfd35f0d9f83?auto=format&fit=crop&w=600&q=80"),

                    // --- COTAS EM DINHEIRO (VALORES MB WAY - SEM ÁLCOOL) ---
                    new Gift(name: "Toma 10€ pra um Hambúrguer", description: "Patrocine o lanche do casal num domingo à noite!", imageUrl: "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Sorvete e Sobremesa (15€)", description: "Adoce o fim de semana dos noivos!", imageUrl: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Cinema com Pipoca Dupla (20€)", description: "Sessão de cinema por conta do convidado favorito.", imageUrl: "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Rodízio de Pizza pro Casal (30€)", description: "Muito queijo e felicidade para os noivos.", imageUrl: "https://images.unsplash.com/photo-1513104890138-7c749659a591?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Terapia de Casal Preventiva (40€)", description: "Para decidir quem lava a louça com diplomacia.", imageUrl: "https://images.unsplash.com/photo-1573496359142-b8d87734a5a2?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Toma 50tão pro Sushi! (50€)", description: "Garanta uma noite romântica com muito sushi.", imageUrl: "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Calma pra Noiva / Spa (60€)", description: "Um dia de massagem para a Emilly relaxar dos preparativos.", imageUrl: "https://images.unsplash.com/photo-1540555700478-4be289fbecef?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Conta de Luz / Energia (70€)", description: "Ajude a manter o ar condicionado ligado no verão.", imageUrl: "https://images.unsplash.com/photo-1473341304170-971dccb5ac1e?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Mimos pro Pet do Casal (80€)", description: "Ração e brinquedos novos para o nosso patudo.", imageUrl: "https://images.unsplash.com/photo-1583511655857-d19b40a7a54e?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Combustível na Lua de Mel (90€)", description: "Pague a gasolina da nossa primeira viagem de casados!", imageUrl: "https://images.unsplash.com/photo-1527018601619-a508a2be00cd?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Jantar Romântico Especial (100€)", description: "Um jantar inesquecível à beira-mar na Lua de Mel.", imageUrl: "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Passeio de Barco na Lua de Mel (120€)", description: "Para tirarmos fotos de cartão-postal.", imageUrl: "https://images.unsplash.com/photo-1544551763-46a013bb70d5?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Parque de Diverssões (150€)", description: "Ingressos e pipoca para um dia super divertido.", imageUrl: "https://images.unsplash.com/photo-1513889961551-628c1e5e2ee9?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Upgrade no Hotel (200€)", description: "Uma suíte especial para a nossa noite de núpcias.", imageUrl: "https://images.unsplash.com/photo-1566073771259-6a8506099945?auto=format&fit=crop&w=600&q=80"),
                    new Gift(name: "Cota: Patrocinador Oficial da Lua de Mel (300€)", description: "Para aquele convidado incrível que quer nos mimar muito!", imageUrl: "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=600&q=80")
            ])
        }
    }

    // Página Principal
    @GetMapping("/")
    String inicio(Model model) {
        List<Gift> todos = giftRepository.findAll()

        // Separa os presentes em Físicos e Cotas MB WAY para a página
        model.addAttribute("presentesFisicos", todos.findAll { !it.name.startsWith("Toma") && !it.name.startsWith("Cota") })
        model.addAttribute("cotasMbway", todos.findAll { it.name.startsWith("Toma") || it.name.startsWith("Cota") })
        model.addAttribute("newRsvp", new Rsvp())

        return "index"
    }

    // Rota de Reserva
    @PostMapping("/reservar")
    String reservarPresente(@RequestParam(value = "giftId") Long giftId,
                            @RequestParam(value = "nome") String nome,
                            @RequestParam(value = "mensagem") String mensagem) {
        Gift presente = giftRepository.findById(giftId).orElse(null)
        if (presente && !presente.reserved) {
            presente.reserved = true
            presente.reservedBy = nome
            presente.message = mensagem
            presente.reservationDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            giftRepository.save(presente)
        }
        return "redirect:/?sucesso=reserva#presentes"
    }

    // Rota RSVP
    @PostMapping("/rsvp")
    String confirmarPresenca(@ModelAttribute Rsvp rsvp) {
        rsvp.confirmationDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        rsvpRepository.save(rsvp)
        return "redirect:/?sucesso=rsvp#rsvp"
    }

    // Painel Administrativo
    @GetMapping("/admin")
    String painelAdmin(@RequestParam(value = "senha", required = false) String senha, Model model) {
        if (senha != "se123") {
            model.addAttribute("erro", senha != null)
            return "login"
        }

        List<Gift> reservados = giftRepository.findByReservedTrue()
        List<Rsvp> rsvps = rsvpRepository.findAll()

        model.addAttribute("reservados", reservados)
        model.addAttribute("totalPresentes", giftRepository.count())
        model.addAttribute("totalReservados", reservados.size())
        model.addAttribute("rsvps", rsvps)
        model.addAttribute("totalConvidadosConfirmed", rsvps.sum { (it.companionsCount ?: 0) + 1 } ?: 0)
        model.addAttribute("senha", senha)

        return "admin"
    }
}