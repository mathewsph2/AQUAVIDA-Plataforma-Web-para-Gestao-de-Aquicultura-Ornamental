<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
  <%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

    <%@ page import="br.com.matheus.dao.ClienteDAO" %>
      <%@ page import="br.com.matheus.dao.TanqueDAO" %>
        <%@ page import="br.com.matheus.dao.PeixeDAO" %>
          <%@ page import="br.com.matheus.dao.UsuarioDAO" %>


            <%@ page import="java.util.List" %>
              <%@ page import="br.com.matheus.model.Cliente" %>


                <% int totalClientes=new ClienteDAO().buscarTodos().size(); int totalTanques=new
                  TanqueDAO().buscarTodos().size(); int totalPeixes=new PeixeDAO().buscarTodos().size(); int
                  totalUsuarios=new UsuarioDAO().buscarTodos().size(); request.setAttribute("totalClientes",
                  totalClientes); request.setAttribute("totalTanques", totalTanques);
                  request.setAttribute("totalPeixes", totalPeixes); request.setAttribute("totalUsuarios",
                  totalUsuarios); %>


                  <!DOCTYPE html>
                  <html lang="en">

                  <head>
                    <meta charset="utf-8">
                    <meta content="width=device-width, initial-scale=1.0" name="viewport">
                    <title>AquaVida</title>
                    <meta name="description" content="">
                    <meta name="keywords" content="">

                    <!-- Favicons -->
                    <link href="assets/img/favicon.png" rel="icon">
                    <link href="assets/img/apple-touch-icon.png" rel="apple-touch-icon">

                    <!-- Fonts -->
                    <link href="https://fonts.googleapis.com" rel="preconnect">
                    <link href="https://fonts.gstatic.com" rel="preconnect" crossorigin>
                    <link
                      href="https://fonts.googleapis.com/css2?family=Roboto:ital,wght@0,100;0,300;0,400;0,500;0,700;0,900;1,100;1,300;1,400;1,500;1,700;1,900&family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&family=Raleway:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap"
                      rel="stylesheet">


                    <!-- Font Awesome -->
                    <link rel="stylesheet"
                      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">


                    <!-- Vendor CSS Files -->
                    <link href="assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
                    <link href="assets/vendor/bootstrap-icons/bootstrap-icons.css" rel="stylesheet">
                    <link href="assets/vendor/aos/aos.css" rel="stylesheet">
                    <link href="assets/vendor/swiper/swiper-bundle.min.css" rel="stylesheet">
                    <link href="assets/vendor/glightbox/css/glightbox.min.css" rel="stylesheet">

                    <!-- Main CSS File -->
                    <link href="assets/css/main.css" rel="stylesheet">

                    <!-- =======================================================
  * Template Name: Multi
  * Template URL: https://bootstrapmade.com/multi-responsive-bootstrap-template/
  * Updated: Aug 07 2024 with Bootstrap v5.3.3
  * Author: BootstrapMade.com
  * License: https://bootstrapmade.com/license/
  ======================================================== -->
                  </head>


                  <script>
                    const urlParams = new URLSearchParams(window.location.search);
                    const newsletter = urlParams.get('newsletter');

                    if (newsletter === 'ok') {
                      alert('E-mail cadastrado com sucesso. Obrigado!');
                      document.getElementById('footer').scrollIntoView({ behavior: 'smooth' });
                    } else if (newsletter === 'duplicado') {
                      alert('Este e-mail já está cadastrado em nossa newsletter.');
                      document.getElementById('footer').scrollIntoView({ behavior: 'smooth' });
                    }
                  </script>


                  <body class="index-page">

                    <header id="header" class="header d-flex align-items-center sticky-top">
                      <div class="container-fluid container-xl position-relative d-flex align-items-center">

                        <a href="index.jsp" class="logo d-flex align-items-center me-auto">
                          <!-- Uncomment the line below if you also wish to use an image logo -->
                          <img src="assets/img/logomarca.png" alt="Logomarca">
                          <!-- <h1 class="sitename">Multi</h1> -->
                        </a>

                        <nav id="navmenu" class="navmenu">
                          <ul>
                            <li><a href="#hero" class="active">Home</a></li>
                            <li><a href="#about">Sobre</a></li>
                            <li><a href="#services">Serviços</a></li>
                            <li><a href="#portfolio">Portifólio</a></li>
                            <li><a href="#team">Equipe</a></li>

                            <!-- <li class="dropdown"><a href="#"><span>Dropdown</span> <i class="bi bi-chevron-down toggle-dropdown"></i></a>
            <ul>
              <li><a href="#">Dropdown 1</a></li>
              <li class="dropdown"><a href="#"><span>Deep Dropdown</span> <i class="bi bi-chevron-down toggle-dropdown"></i></a>
                <ul>
                  <li><a href="#">Deep Dropdown 1</a></li>
                  <li><a href="#">Deep Dropdown 2</a></li>
                  <li><a href="#">Deep Dropdown 3</a></li>
                  <li><a href="#">Deep Dropdown 4</a></li>
                  <li><a href="#">Deep Dropdown 5</a></li>
                </ul>
              </li>
              <li><a href="#">Dropdown 2</a></li>
              <li><a href="#">Dropdown 3</a></li>
              <li><a href="#">Dropdown 4</a></li>
            </ul>
          </li> -->

                            <li><a href="#contact">Contato</a></li>
                          </ul>
                          <i class="mobile-nav-toggle d-xl-none bi bi-list"></i>
                        </nav>

                        <a class="btn-getstarted" href="login.jsp">Área Restrita</a>

                      </div>
                    </header>

                    <main class="main">

                      <!-- Hero Section -->
                      <section id="hero" class="hero section dark-background">

                        <div id="hero-carousel" class="carousel slide carousel-fade" data-bs-ride="carousel"
                          data-bs-interval="5000">

                          <div class="carousel-item active">
                            <img src="assets/img/hero-carousel/hero-carousel-1.png" alt="">
                            <div class="carousel-container">
                              <h2>Bem vindo à AquaVida<br></h2>
                              <p>Descubra um universo de cores e movimento. Nossos peixes ornamentais trazem vida e
                                harmonia para qualquer ambiente, com espécies selecionadas e cuidados profissionais que
                                garantem beleza e bem-estar.</p>
                              <a href="#featured-services" class="btn-get-started">Saiba mais</a>
                            </div>
                          </div><!-- End Carousel Item -->

                          <div class="carousel-item">
                            <img src="assets/img/hero-carousel/hero-carousel-2.png" alt="">
                            <div class="carousel-container">
                              <h2>O encanto das águas</h2>
                              <p>Na AquaVida, cada aquário é uma obra de arte viva. Explore nossa variedade de peixes e
                                acessórios e transforme seu espaço em um refúgio natural cheio de energia e
                                tranquilidade.</p>
                              <a href="#featured-services" class="btn-get-started">Saiba mais</a>
                            </div>
                          </div><!-- End Carousel Item -->

                          <div class="carousel-item">
                            <img src="assets/img/hero-carousel/hero-carousel-3.png" alt="">
                            <div class="carousel-container">
                              <h2>Cuidar é nossa paixão</h2>
                              <p>Mais do que vender peixes, cultivamos experiências. Oferecemos orientação especializada
                                e produtos de qualidade para que seu aquário seja sempre um ambiente saudável e
                                vibrante.</p>
                              <a href="#featured-services" class="btn-get-started">Saiba mais</a>
                            </div>
                          </div><!-- End Carousel Item -->

                          <a class="carousel-control-prev" href="#hero-carousel" role="button" data-bs-slide="prev">
                            <span class="carousel-control-prev-icon bi bi-chevron-left" aria-hidden="true"></span>
                          </a>

                          <a class="carousel-control-next" href="#hero-carousel" role="button" data-bs-slide="next">
                            <span class="carousel-control-next-icon bi bi-chevron-right" aria-hidden="true"></span>
                          </a>

                          <ol class="carousel-indicators"></ol>

                        </div>

                      </section><!-- /Hero Section -->

                      <!-- About Section -->
                      <section id="about" class="about section">

                        <!-- Section Title -->
                        <div class="container section-title" data-aos="fade-up">
                          <h2>About</h2>
                          <div><span>Sobre a AquaVida</span> </div>
                        </div><!-- End Section Title -->

                        <div class="container">

                          <div class="row gy-4">

                            <div class="col-lg-6 content" data-aos="fade-up" data-aos-delay="100">
                              <p>
                                Na AquaVida, acreditamos que cada aquário é mais do que um espaço decorativo — é um
                                universo vivo que inspira bem-estar e beleza. Nossa missão é oferecer peixes ornamentais
                                de qualidade e cuidados profissionais para transformar ambientes em experiências únicas.
                              </p>
                              <ul>
                                <li><i class="bi bi-check2-circle"></i> <span>Variedade de espécies cuidadosamente
                                    selecionadas.</span></li>
                                <li><i class="bi bi-check2-circle"></i> <span>Orientação especializada para manter seu
                                    aquário saudável.</span></li>
                                <li><i class="bi bi-check2-circle"></i> <span>Produtos de confiança que garantem
                                    durabilidade e segurança.</span></li>
                              </ul>
                            </div>

                            <div class="col-lg-6" data-aos="fade-up" data-aos-delay="200">



                              <p>Mais do que uma loja, somos apaixonados pelo mundo aquático. Trabalhamos para que cada
                                cliente encontre o peixe ideal e receba suporte completo para cuidar de seu aquário com
                                tranquilidade.</p>
                              <a href="#" class="read-more"><span>Saiba mais</span><i class="bi bi-arrow-right"></i></a>
                            </div>

                          </div>

                        </div>

                      </section><!-- /About Section -->





                      <!-- Stats Section -->
                      <section id="stats" class="stats section">
                        <div class="container" data-aos="fade-up" data-aos-delay="100">
                          <div class="row gy-4">

                            <div class="col-lg-3 col-md-6 d-flex flex-column align-items-center">
                              <i class="bi bi-emoji-smile"></i>
                              <div class="stats-item">
                                <span data-purecounter-start="0" data-purecounter-end="${totalClientes}"
                                  data-purecounter-duration="1" class="purecounter"></span>
                                <p>Clientes Felizes</p>
                              </div>
                            </div>

                            <div class="col-lg-3 col-md-6 d-flex flex-column align-items-center">
                              <i class="bi bi-journal-richtext"></i>
                              <div class="stats-item">
                                <span data-purecounter-start="0" data-purecounter-end="${totalTanques}"
                                  data-purecounter-duration="1" class="purecounter"></span>
                                <p>Tanques</p>
                              </div>
                            </div>

                            <div class="col-lg-3 col-md-6 d-flex flex-column align-items-center">
                              <i class="fa-solid fa-fish"></i>
                              <div class="stats-item">
                                <span data-purecounter-start="0" data-purecounter-end="${totalPeixes}"
                                  data-purecounter-duration="1" class="purecounter"></span>
                                <p>Espécies</p>
                              </div>
                            </div>

                            <div class="col-lg-3 col-md-6 d-flex flex-column align-items-center">
                              <i class="bi bi-people"></i>
                              <div class="stats-item">
                                <span data-purecounter-start="0" data-purecounter-end="${totalUsuarios}"
                                  data-purecounter-duration="1" class="purecounter"></span>
                                <p>Equipe Dedicada</p>
                              </div>
                            </div>

                          </div>
                        </div>
                      </section>




                      <!-- Features Section -->
                      <section id="features" class="features section">

                        <div class="container">

                          <div class="row gy-4">

                            <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="100">
                              <h3>Variedade de Espécies</h3>
                              <p>Na AquaVida você encontra uma ampla seleção de peixes ornamentais, cada um escolhido
                                para trazer beleza e diversidade ao seu aquário.</p>
                              <ul class="list-unstyled">
                                <li><i class="bi bi-check2"></i> <span> Kois e Carpas </span></li>
                                <li><i class="bi bi-check2"></i> <span>Betta Splendens </span></li>
                                <li><i class="bi bi-check2"></i> <span>Tetras e Neon</span></li>
                              </ul>
                            </div><!-- End feature item-->

                            <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="200">
                              <h3>Cuidados Profissionais</h3>
                              <p>Nosso compromisso é com a saúde e bem-estar dos peixes. Oferecemos orientação
                                especializada para que seu aquário seja sempre equilibrado.</p>

                              <ul class="list-unstyled">
                                <li><i class="bi bi-check2"></i> <span>Consultoria personalizada</span></li>
                                <li><i class="bi bi-check2"></i> <span>Produtos de qualidade</span></li>
                                <li><i class="bi bi-check2"></i> <span>Suporte contínuo</span></li>
                              </ul>
                            </div><!-- End feature item-->

                            <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="300">
                              <h3>Ambiente Saudável</h3>
                              <p>Acreditamos que um aquário é um ecossistema vivo. Por isso, trabalhamos para que cada
                                detalhe contribua para a harmonia aquática.</p>
                              <ul class="list-unstyled">
                                <li><i class="bi bi-check2"></i> <span>Plantas naturais</span></li>
                                <li><i class="bi bi-check2"></i> <span>Decoração temática</span></li>
                                <li><i class="bi bi-check2"></i> <span>Manutenção preventiva</span></li>
                              </ul>
                            </div><!-- End feature item-->

                            <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="400">
                              <h3>Experiência AquaVida</h3>
                              <p>Mais do que uma loja, somos apaixonados pelo mundo aquático. Queremos que cada cliente
                                viva a magia de ter um aquário único.</p>
                              <ul class="list-unstyled">
                                <li><i class="bi bi-check2"></i> <span>Atendimento especializado</span></li>
                                <li><i class="bi bi-check2"></i> <span>Eventos e workshops</span></li>
                                <li><i class="bi bi-check2"></i> <span>Comunidade de aquaristas</span></li>
                              </ul>
                            </div><!-- End feature item-->

                          </div>

                        </div>

                      </section><!-- /Features Section -->




                      <!-- Services Section -->
                      <section id="services" class="services section">

                        <!-- Section Title -->
                        <div class="container section-title" data-aos="fade-up">
                          <h2>Services</h2>
                          <div><span>Serviços AquaVida</span></div>
                        </div>

                        <div class="container">
                          <div class="row gy-4">

                            <!-- 1. Cuidados e Manutenção -->
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="100">
                              <div class="service-item position-relative">
                                <div class="icon">
                                  <i class="bi bi-wrench-adjustable"></i> <!-- 🔧 ferramenta de manutenção -->
                                </div>
                                <a href="service-details.html" class="stretched-link">
                                  <h3>Cuidados e Manutenção</h3>
                                </a>
                                <p>Manutenção completa para manter seu aquário saudável e equilibrado.</p>
                              </div>
                            </div>

                            <!-- 2. Consultoria Ambiental -->
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="200">
                              <div class="service-item position-relative">
                                <div class="icon">
                                  <i class="bi bi-tree"></i> <!-- 🌳 natureza/ambiente -->
                                </div>
                                <a href="service-details.html" class="stretched-link">
                                  <h3>Consultoria Ambiental</h3>
                                </a>
                                <p>Orientação especializada para garantir o bem-estar dos peixes e plantas.</p>
                              </div>
                            </div>

                            <!-- 3. Design de Aquários -->
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="300">
                              <div class="service-item position-relative">
                                <div class="icon">
                                  <i class="bi bi-palette"></i> <!-- 🎨 design/arte -->
                                </div>
                                <a href="service-details.html" class="stretched-link">
                                  <h3>Design de Aquários</h3>
                                </a>
                                <p>Projetos personalizados que transformam ambientes em espaços vivos.</p>
                              </div>
                            </div>

                            <!-- 4. Aquários Sob Medida -->
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="400">
                              <div class="service-item position-relative">
                                <div class="icon">
                                  <i class="bi bi-rulers"></i> <!-- 📐 medidas/personalizado -->
                                </div>
                                <a href="service-details.html" class="stretched-link">
                                  <h3>Aquários Sob Medida</h3>
                                </a>
                                <p>Criação de aquários exclusivos para residências e empresas.</p>
                              </div>
                            </div>

                            <!-- 5. Peixes Ornamentais Premium -->
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="500">
                              <div class="service-item position-relative">
                                <div class="icon">
                                  <i class="bi bi-stars"></i> <!-- ⭐ premium/exclusivo -->
                                </div>
                                <a href="service-details.html" class="stretched-link">
                                  <h3>Peixes Ornamentais Premium</h3>
                                </a>
                                <p>Seleção das espécies mais belas e saudáveis para o seu espaço.</p>
                              </div>
                            </div>

                            <!-- 6. Serviço de Limpeza e Suporte -->
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="600">
                              <div class="service-item position-relative">
                                <div class="icon">
                                  <i class="bi bi-droplet-half"></i> <!-- 💧 água/limpeza -->
                                </div>
                                <a href="service-details.html" class="stretched-link">
                                  <h3>Serviço de Limpeza e Suporte</h3>
                                </a>
                                <p>Equipe especializada para cuidar do seu aquário com segurança e carinho.</p>
                              </div>
                            </div>

                          </div>
                        </div>

                      </section>






                      <!-- Testimonials Section -->
                      <section id="testimonials" class="testimonials section light-background">

                        <!-- Section Title -->
                        <div class="container section-title" data-aos="fade-up">
                          <h2>Depoimentos</h2>
                          <div><span>Clientes satisfeitos, aquários encantadores</span></div>
                        </div><!-- End Section Title -->

                        <div class="container" data-aos="fade-up" data-aos-delay="100">

                          <div class="swiper init-swiper">
                            <script type="application/json" class="swiper-config">
            {
              "loop": true,
              "speed": 600,
              "autoplay": {
                "delay": 5000
              },
              "slidesPerView": "auto",
              "pagination": {
                "el": ".swiper-pagination",
                "type": "bullets",
                "clickable": true
              },
              "breakpoints": {
                "320": {
                  "slidesPerView": 1,
                  "spaceBetween": 40
                },
                "1200": {
                  "slidesPerView": 2,
                  "spaceBetween": 20
                }
              }
            }
          </script>
                            <div class="swiper-wrapper">

                              <div class="swiper-slide">
                                <div class="testimonial-wrap">
                                  <div class="testimonial-item">
                                    <img src="assets/img/testimonials/testimonials-1.jpg" class="testimonial-img"
                                      alt="">
                                    <h3>Carlos Mendes</h3>
                                    <h4>Aquarista experiente</h4>
                                    <div class="stars">
                                      <i class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i>
                                    </div>
                                    <p>
                                      <i class="bi bi-quote quote-icon-left"></i>
                                      <span>Visitar a loja AquaVida é sempre inspirador. Além dos peixes, encontro
                                        produtos de confiança e dicas valiosas para manter meu aquário vibrante.</span>
                                      <i class="bi bi-quote quote-icon-right"></i>
                                    </p>
                                  </div>
                                </div>
                              </div><!-- End testimonial item -->

                              <div class="swiper-slide">
                                <div class="testimonial-wrap">
                                  <div class="testimonial-item">
                                    <img src="assets/img/testimonials/testimonials-2.jpg" class="testimonial-img"
                                      alt="">
                                    <h3>Ana Souza</h3>
                                    <h4>Designer de interiores</h4>
                                    <div class="stars">
                                      <i class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i>
                                    </div>
                                    <p>
                                      <i class="bi bi-quote quote-icon-left"></i>
                                      <span>Os peixes são saudáveis e bem cuidados. Recebi todas as orientações
                                        necessárias para manter meu aquário equilibrado. Recomendo sem hesitar.</span>
                                      <i class="bi bi-quote quote-icon-right"></i>
                                    </p>
                                  </div>
                                </div>
                              </div><!-- End testimonial item -->

                              <div class="swiper-slide">
                                <div class="testimonial-wrap">
                                  <div class="testimonial-item">
                                    <img src="assets/img/testimonials/testimonials-3.jpg" class="testimonial-img"
                                      alt="">
                                    <h3>Mariana Lopes</h3>
                                    <h4>Arquiteta</h4>
                                    <div class="stars">
                                      <i class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i>
                                    </div>
                                    <p>
                                      <i class="bi bi-quote quote-icon-left"></i>
                                      <span>Comprei meus primeiros peixes ornamentais na AquaVida e fiquei impressionado
                                        com a variedade e o atendimento. Meu aquário nunca esteve tão bonito!</span>
                                      <i class="bi bi-quote quote-icon-right"></i>
                                    </p>
                                  </div>
                                </div>
                              </div><!-- End testimonial item -->

                              <div class="swiper-slide">
                                <div class="testimonial-wrap">
                                  <div class="testimonial-item">
                                    <img src="assets/img/testimonials/testimonials-4.jpg" class="testimonial-img"
                                      alt="">
                                    <h3>Ricardo Almeida</h3>
                                    <h4>Empresário</h4>
                                    <div class="stars">
                                      <i class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i>
                                    </div>
                                    <p>
                                      <i class="bi bi-quote quote-icon-left"></i>
                                      <span>Fui muito bem orientado desde a escolha das espécies até os cuidados
                                        diários. A equipe da AquaVida realmente se preocupa com o sucesso dos
                                        clientes.</span>
                                      <i class="bi bi-quote quote-icon-right"></i>
                                    </p>
                                  </div>
                                </div>
                              </div><!-- End testimonial item -->

                              <div class="swiper-slide">
                                <div class="testimonial-wrap">
                                  <div class="testimonial-item">
                                    <img src="assets/img/testimonials/testimonials-5.jpg" class="testimonial-img"
                                      alt="">
                                    <h3>Zezinho da Silva</h3>
                                    <h4>Programador</h4>
                                    <div class="stars">
                                      <i class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i><i class="bi bi-star-fill"></i><i
                                        class="bi bi-star-fill"></i>
                                    </div>
                                    <p>
                                      <i class="bi bi-quote quote-icon-left"></i>
                                      <span>Depois que comprei meus peixes na AquaVida, minha sala ganhou vida. É
                                        incrível como um aquário bem cuidado muda completamente a energia do
                                        espaço.</span>
                                      <i class="bi bi-quote quote-icon-right"></i>
                                    </p>
                                  </div>
                                </div>
                              </div><!-- End testimonial item -->

                            </div>
                            <div class="swiper-pagination"></div>
                          </div>

                        </div>

                      </section><!-- /Testimonials Section -->

                      <!-- Call To Action Section -->
                      <section id="call-to-action" class="call-to-action section dark-background">

                        <img src="assets/img/cta-bg.png" alt="">

                        <div class="container">
                          <div class="row justify-content-center" data-aos="zoom-in" data-aos-delay="100">
                            <div class="col-xl-10">
                              <div class="text-center">
                                <h3>Mais que aquários — experiências vivas</h3>
                                <p>Mergulhe em um novo universo de cores, movimento e tranquilidade.
                                  Descubra a beleza que transforma cada aquário em uma obra viva.</p>
                                <a class="cta-btn" href="#">Saiba mais</a>
                              </div>
                            </div>
                          </div>
                        </div>

                      </section><!-- /Call To Action Section -->

                      <!-- Portfolio Section -->
                      <section id="portfolio" class="portfolio section">

                        <!-- Section Title -->
                        <div class="container section-title" data-aos="fade-up">
                          <h2>Portfolio</h2>
                          <div><span>Peixes em destaque</span></div>
                        </div><!-- End Section Title -->

                        <div class="container">

                          <div class="isotope-layout" data-default-filter="*" data-layout="masonry"
                            data-sort="original-order">

                            <ul class="portfolio-filters isotope-filters" data-aos="fade-up" data-aos-delay="100">
                              <li data-filter="*" class="filter-active">Todos</li>
                              <li data-filter=".filter-app">Água Fria</li>
                              <li data-filter=".filter-product">Tropicais</li>
                              <li data-filter=".filter-branding">Comunitários</li>
                              <li data-filter=".filter-books">Peixes de Fundo</li>
                            </ul><!-- End Portfolio Filters -->

                            <div class="row gy-4 isotope-container" data-aos="fade-up" data-aos-delay="200">

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-app">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/koi_vermelho_e_branco.png"
                                    data-gallery="portfolio-gallery-app" class="glightbox"><img
                                      src="assets/img/portfolio/koi_vermelho_e_branco.png" class="img-fluid" alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">koi vermelho e branco</a>
                                    </h4>
                                    <p>Símbolo de elegância e tranquilidade, com cores vibrantes e natação graciosa.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-product">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Betta_Splendens.png"
                                    data-gallery="portfolio-gallery-app" class="glightbox"><img
                                      src="assets/img/portfolio/Betta_Splendens.png" class="img-fluid" alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Betta Splendenssim</a>
                                    </h4>
                                    <p>Peixe de personalidade forte e nadadeiras exuberantes, ideal para aquários
                                      individuais.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-branding">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Tetra_Neon.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Tetra_Neon.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Tetra Neon</a></h4>
                                    <p>Pequeno e colorido, ótimo para aquários comunitários e ambientes tropicais.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-books">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Goldfish.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Goldfish.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Goldfish</a></h4>
                                    <p>Clássico e encantador, perfeito para iniciantes e aquários de água fria.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-app">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Guppy.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Guppy.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Guppy</a></h4>
                                    <p>Colorido e ativo, com caudas variadas e fáceis de cuidar.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-product">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Molly.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Molly.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Molly</a></h4>
                                    <p>Elegante e resistente, disponível em cores como preto, dourado e prata.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-branding">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Platy.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Platy.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Platy</a></h4>
                                    <p>Peixe pacífico e vibrante, excelente para aquários com várias espécies.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-books">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Angelfish.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Angelfish.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Angelfish</a></h4>
                                    <p>Majestoso e imponente, com nadadeiras longas e comportamento tranquilo.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-app">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Discus.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Discus.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Discus</a></h4>
                                    <p>De corpo arredondado e cores intensas, considerado o “rei dos aquários”.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-product">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Swordtail.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Swordtail.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Swordtail</a></h4>
                                    <p>Com cauda alongada e comportamento ativo, traz movimento ao aquário.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-branding">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Corydora.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Corydora.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Corydora</a></h4>
                                    <p>Peixe de fundo que ajuda na limpeza, simpático e sociável.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                              <div class="col-lg-4 col-md-6 portfolio-item isotope-item filter-books">
                                <div class="portfolio-content h-100">
                                  <a href="assets/img/portfolio/Zebra_Danio.png" data-gallery="portfolio-gallery-app"
                                    class="glightbox"><img src="assets/img/portfolio/Zebra_Danio.png" class="img-fluid"
                                      alt=""></a>
                                  <div class="portfolio-info">
                                    <h4><a href="portfolio-details.html" title="More Details">Zebra Danio</a></h4>
                                    <p>Ágil e resistente, com listras horizontais que lembram uma zebra.</p>
                                  </div>
                                </div>
                              </div><!-- End Portfolio Item -->

                            </div><!-- End Portfolio Container -->

                          </div>

                        </div>

                      </section><!-- /Portfolio Section -->





                      <!-- Team Section -->
                      <section id="team" class="team section">

                        <!-- Section Title -->
                        <div class="container section-title" data-aos="fade-up">
                          <h2>Team</h2>
                          <div><span>Equipe de Especialistas</span></div>
                        </div>

                        <div class="container">
                          <div class="row gy-4">

                            <div class="col-xl-3 col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="100">
                              <div class="member">
                                <img src="assets/img/team/team-1.png" class="img-fluid" alt="Rafael Mendonça">
                                <div class="member-info">
                                  <div class="member-info-content">
                                    <h4>Rafael Mendonça</h4>
                                    <span>Fundador & Aquarista Sênior</span>
                                  </div>
                                  <div class="social">
                                    <a href=""><i class="bi bi-twitter-x"></i></a>
                                    <a href=""><i class="bi bi-facebook"></i></a>
                                    <a href=""><i class="bi bi-instagram"></i></a>
                                    <a href=""><i class="bi bi-linkedin"></i></a>
                                  </div>
                                </div>
                              </div>
                            </div><!-- End Team Member -->

                            <div class="col-xl-3 col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="200">
                              <div class="member">
                                <img src="assets/img/team/team-2.png" class="img-fluid" alt="Camila Souza">
                                <div class="member-info">
                                  <div class="member-info-content">
                                    <h4>Camila Souza</h4>
                                    <span>Bióloga & Consultora Ambiental</span>
                                  </div>
                                  <div class="social">
                                    <a href=""><i class="bi bi-twitter-x"></i></a>
                                    <a href=""><i class="bi bi-facebook"></i></a>
                                    <a href=""><i class="bi bi-instagram"></i></a>
                                    <a href=""><i class="bi bi-linkedin"></i></a>
                                  </div>
                                </div>
                              </div>
                            </div><!-- End Team Member -->

                            <div class="col-xl-3 col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="300">
                              <div class="member">
                                <img src="assets/img/team/team-3.png" class="img-fluid" alt="Lucas Ferreira">
                                <div class="member-info">
                                  <div class="member-info-content">
                                    <h4>Lucas Ferreira</h4>
                                    <span>Designer de Aquários</span>
                                  </div>
                                  <div class="social">
                                    <a href=""><i class="bi bi-twitter-x"></i></a>
                                    <a href=""><i class="bi bi-facebook"></i></a>
                                    <a href=""><i class="bi bi-instagram"></i></a>
                                    <a href=""><i class="bi bi-linkedin"></i></a>
                                  </div>
                                </div>
                              </div>
                            </div><!-- End Team Member -->

                            <div class="col-xl-3 col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="400">
                              <div class="member">
                                <img src="assets/img/team/team-4.png" class="img-fluid" alt="Fernanda Lima">
                                <div class="member-info">
                                  <div class="member-info-content">
                                    <h4>Fernanda Lima</h4>
                                    <span>Especialista em Peixes Ornamentais</span>
                                  </div>
                                  <div class="social">
                                    <a href=""><i class="bi bi-twitter-x"></i></a>
                                    <a href=""><i class="bi bi-facebook"></i></a>
                                    <a href=""><i class="bi bi-instagram"></i></a>
                                    <a href=""><i class="bi bi-linkedin"></i></a>
                                  </div>
                                </div>
                              </div>
                            </div><!-- End Team Member -->

                          </div>
                        </div>

                      </section><!-- /Team Section -->






                      <!-- Pricing Section -->
                      <!-- /Pricing Section -->

                      <!-- Faq Section -->
                      <section id="faq" class="faq section">

                        <!-- Section Title -->
                        <div class="container section-title" data-aos="fade-up">
                          <h2>Perguntas Frequentes</h2>
                          <div> <span class="description-title">Perguntas frequentes</span></div>
                        </div><!-- End Section Title -->

                        <div class="container">

                          <div class="row faq-item" data-aos="fade-up" data-aos-delay="100">
                            <div class="col-lg-5 d-flex">
                              <i class="bi bi-question-circle"></i>
                              <h4>Quais espécies de peixes ornamentais vocês oferecem?</h4>
                            </div>
                            <div class="col-lg-7">
                              <p>
                                Na AquaVida trabalhamos com uma ampla variedade de espécies, incluindo kois, bettas,
                                tetras, goldfish e muitas outras. Todas são selecionadas com cuidado para garantir saúde
                                e beleza.
                              </p>
                            </div>
                          </div><!-- End F.A.Q Item-->

                          <div class="row faq-item" data-aos="fade-up" data-aos-delay="200">
                            <div class="col-lg-5 d-flex">
                              <i class="bi bi-question-circle"></i>
                              <h4>Como devo cuidar dos peixes após a compra?</h4>
                            </div>
                            <div class="col-lg-7">
                              <p>
                                Nossa equipe fornece orientação personalizada sobre alimentação, manutenção da água e
                                convivência entre espécies. Também oferecemos produtos de qualidade para facilitar o
                                cuidado diário.
                              </p>
                            </div>
                          </div><!-- End F.A.Q Item-->

                          <div class="row faq-item" data-aos="fade-up" data-aos-delay="300">
                            <div class="col-lg-5 d-flex">
                              <i class="bi bi-question-circle"></i>
                              <h4>Vocês oferecem suporte para montagem de aquários?</h4>
                            </div>
                            <div class="col-lg-7">
                              <p>
                                Sim! A AquaVida ajuda desde a escolha dos peixes até a montagem completa do aquário,
                                incluindo plantas, decoração e sistemas de filtragem, para que seu ambiente seja
                                saudável e encantador.
                              </p>
                            </div>
                          </div><!-- End F.A.Q Item-->

                          <div class="row faq-item" data-aos="fade-up" data-aos-delay="400">
                            <div class="col-lg-5 d-flex">
                              <i class="bi bi-question-circle"></i>
                              <h4>Vocês entregam peixes em domicílio?</h4>
                            </div>
                            <div class="col-lg-7">
                              <p>
                                Sim, oferecemos serviço de entrega especializado para garantir que os peixes cheguem em
                                segurança e com todo o cuidado necessário até sua casa.
                              </p>
                            </div>
                          </div><!-- End F.A.Q Item-->

                          <div class="row faq-item" data-aos="fade-up" data-aos-delay="500">
                            <div class="col-lg-5 d-flex">
                              <i class="bi bi-question-circle"></i>
                              <h4>Posso misturar diferentes espécies no mesmo aquário?</h4>
                            </div>
                            <div class="col-lg-7">
                              <p>
                                Depende da compatibilidade entre elas. Nossa equipe orienta sobre espécies que convivem
                                bem e ajuda a montar um aquário equilibrado e saudável.
                              </p>
                            </div>
                          </div><!-- End F.A.Q Item-->

                        </div>

                      </section><!-- /Faq Section -->

                      <!-- Contact Section -->
                      <section id="contact" class="contact section light-background">

                        <!-- Section Title -->
                        <div class="container section-title" data-aos="fade-up">
                          <h2>Contact</h2>
                          <div><span>Entre em contato conosco</span></div>
                        </div><!-- End Section Title -->

                        <div class="container" data-aos="fade-up" data-aos-delay="100">

                          <div class="row gy-4">
                            <div class="col-lg-6 ">
                              <div class="row gy-4">

                                <div class="col-lg-12">
                                  <div class="info-item d-flex flex-column justify-content-center align-items-center"
                                    data-aos="fade-up" data-aos-delay="200">
                                    <i class="bi bi-geo-alt"></i>
                                    <h3>Endereço</h3>
                                    <p>Avenida Presidente Costa e Silva, São Pedro, Juiz de Fora, 2391</p>
                                  </div>
                                </div><!-- End Info Item -->

                                <div class="col-md-6">
                                  <div class="info-item d-flex flex-column justify-content-center align-items-center"
                                    data-aos="fade-up" data-aos-delay="300">
                                    <i class="bi bi-telephone"></i>
                                    <h3>Fale conosco</h3>
                                    <p>(32)99999-9999</p>
                                  </div>
                                </div><!-- End Info Item -->

                                <div class="col-md-6">
                                  <div class="info-item d-flex flex-column justify-content-center align-items-center"
                                    data-aos="fade-up" data-aos-delay="400">
                                    <i class="bi bi-envelope"></i>
                                    <h3>Email</h3>
                                    <p>contato@aquavida.com.br</p>
                                  </div>
                                </div><!-- End Info Item -->

                              </div>
                            </div>

                            <div class="col-lg-6">
                              <form action="forms/contact.php" method="post" class="php-email-form" data-aos="fade-up"
                                data-aos-delay="500">
                                <div class="row gy-4">

                                  <div class="col-md-6">
                                    <input type="text" name="name" class="form-control" placeholder="Seu nome"
                                      required="">
                                  </div>

                                  <div class="col-md-6 ">
                                    <input type="email" class="form-control" name="email"
                                      placeholder="Seu melhor e-mail" required="">
                                  </div>

                                  <div class="col-md-12">
                                    <input type="text" class="form-control" name="subject" placeholder="Assunto"
                                      required="">
                                  </div>




                                  <div class="col-md-12">
                                    <textarea class="form-control" name="message" rows="4" placeholder="Mensagem"
                                      required=""></textarea>
                                  </div>

                                  <div class="col-md-12 text-center">
                                    <div class="loading">Loading</div>
                                    <div class="error-message"></div>
                                    <div class="sent-message">Your message has been sent. Thank you!</div>

                                    <button type="submit">Enviar</button>
                                  </div>

                                </div>
                              </form>
                            </div><!-- End Contact Form -->

                          </div>

                        </div>

                      </section><!-- /Contact Section -->

                    </main>

                    <footer id="footer" class="footer dark-background">

                      <div class="container footer-top">
                        <div class="row gy-4">
                          <div class="col-lg-4 col-md-6 footer-about">
                            <a href="index.html" class="logo d-flex align-items-center">
                              <span class="sitename">AquaVida</span>
                            </a>
                            <div class="footer-contact pt-3">
                              <p>Avenida Presidente Costa e Silva</p>
                              <p>São Pedro, Juiz de Fora, 2391</p>
                              <p class="mt-3"><strong>Telefone:</strong> <span>(32)99999-9999</span></p>
                              <p><strong>Email:</strong> <span>contato@aquavida.com.br</span></p>
                            </div>
                            <div class="social-links d-flex mt-4">
                              <a href=""><i class="bi bi-twitter-x"></i></a>
                              <a href=""><i class="bi bi-facebook"></i></a>
                              <a href=""><i class="bi bi-instagram"></i></a>
                              <a href=""><i class="bi bi-linkedin"></i></a>
                            </div>
                          </div>

                          <div class="col-lg-2 col-md-3 footer-links">
                            <h4>Links úteis</h4>
                            <ul>
                              <li><a href="#">Início</a></li>
                              <li><a href="#">Sobre nós</a></li>
                              <li><a href="#">Serviços</a></li>
                              <li><a href="#">Termos de serviço</a></li>
                              <li><a href="#">Política de Privacidade</a></li>
                            </ul>
                          </div>

                          <div class="col-lg-2 col-md-3 footer-links">
                            <h4>Serviços</h4>
                            <ul>
                              <li><a href="#">Cuidados e Manutenção</a></li>
                              <li><a href="#">Consultoria Ambiental</a></li>
                              <li><a href="#">Design de Aquários</a></li>
                              <li><a href="#">Aquários sob medida</a></li>
                              <li><a href="#">Peixes Ornamentais Premium</a></li>
                            </ul>
                          </div>




                          <div class="col-lg-4 col-md-12 footer-newsletter">
                            <h4>Newsletter</h4>
                            <p>Assine nossa newsletter e receba as últimas novidades sobre nossos produtos e serviços!
                            </p>

                            <form action="/newsletter/save" method="post">
                              <div class="newsletter-form">
                                <input type="email" name="email" placeholder="Seu e-mail" required>
                                <input type="submit" value="Assinar">
                              </div>
                            </form>

                          </div>


                        </div>
                      </div>

                      <div class="container copyright text-center mt-4">
                        <p>© <span>Copyright</span> <strong class="px-1 sitename">AquaVida</strong> <span>Todos os
                            direitos reservados</span></p>
                        <div class="credits">
                          <!-- All the links in the footer should remain intact. -->
                          <!-- You can delete the links only if you've purchased the pro version. -->
                          <!-- Licensing information: https://bootstrapmade.com/license/ -->
                          <!-- Purchase the pro version with working PHP/AJAX contact form: [buy-url] -->
                          Designed by <a href="https://bootstrapmade.com/">BootstrapMade</a> | <a
                            href="https://bootstrapmade.com/tools/">DevTools</a>
                        </div>
                      </div>

                    </footer>

                    <!-- Scroll Top -->
                    <a href="#" id="scroll-top" class="scroll-top d-flex align-items-center justify-content-center"><i
                        class="bi bi-arrow-up-short"></i></a>

                    <!-- Preloader -->
                    <div id="preloader">
                      <div></div>
                      <div></div>
                      <div></div>
                      <div></div>
                    </div>

                    <!-- Vendor JS Files -->
                    <script src="assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
                    <script src="assets/vendor/php-email-form/validate.js"></script>
                    <script src="assets/vendor/aos/aos.js"></script>
                    <script src="assets/vendor/purecounter/purecounter_vanilla.js"></script>
                    <script src="assets/vendor/swiper/swiper-bundle.min.js"></script>
                    <script src="assets/vendor/glightbox/js/glightbox.min.js"></script>
                    <script src="assets/vendor/imagesloaded/imagesloaded.pkgd.min.js"></script>
                    <script src="assets/vendor/isotope-layout/isotope.pkgd.min.js"></script>

                    <!-- Main JS File -->
                    <script src="assets/js/main.js"></script>

                  </body>

                  </html>