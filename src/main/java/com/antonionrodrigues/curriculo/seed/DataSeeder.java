package com.antonionrodrigues.curriculo.seed;

import com.antonionrodrigues.curriculo.curriculum.Education;
import com.antonionrodrigues.curriculo.curriculum.EducationCategory;
import com.antonionrodrigues.curriculo.curriculum.EducationRepository;
import com.antonionrodrigues.curriculo.curriculum.Experience;
import com.antonionrodrigues.curriculo.curriculum.ExperienceCategory;
import com.antonionrodrigues.curriculo.curriculum.ExperienceRepository;
import com.antonionrodrigues.curriculo.project.Project;
import com.antonionrodrigues.curriculo.project.ProjectRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * Seeds the database with the CV and portfolio content that used to be hard-coded
 * in {@code FillCurriculo}. Runs only when the tables are empty, so it is safe
 * with both the in-memory H2 default and a persistent PostgreSQL database.
 */
@Component
public class DataSeeder implements ApplicationRunner {

    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final ProjectRepository projectRepository;

    public DataSeeder(EducationRepository educationRepository,
                      ExperienceRepository experienceRepository,
                      ProjectRepository projectRepository) {
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        seedEducation();
        seedExperience();
        seedProjects();
    }

    private void seedEducation() {
        if (educationRepository.count() > 0) {
            return;
        }
        educationRepository.saveAll(java.util.List.of(
                education(EducationCategory.PROGRAMMING, 2012, null,
                        "Oracle Certified Expert, Java Platform, EE 6 Web Component Developer",
                        "Exame de certificação (1Z0-899) ao nível do Java Enterprise Edition 6.",
                        "Oracle Certified Expert"),
                education(EducationCategory.PROGRAMMING, 2012, null,
                        "Oracle Certified Professional, Java SE 6 Programmer",
                        "Exame de certificação (1Z0-851) ao nível do Java Standard Edition 6.",
                        "Oracle Certified Professional"),
                education(EducationCategory.PROGRAMMING, 2012, null,
                        "Business Component Development with EJB Technology, Java EE 6",
                        text("""
                                Introdução ao Java EE, implementação de session beans, acesso a session beans,
                                conceitos avançados de session beans, singleton session beans, desenvolvimento de
                                aplicações Java EE com messaging, message-driven beans, timer services,
                                interceptores, transações, segurança e boas práticas com EJB.
                                """),
                        "Academia de Java/Rumos"),
                education(EducationCategory.PROGRAMMING, 2012, null,
                        "Web Component Development with Servlet and JSP",
                        text("""
                                Introdução a servlets e Java Server Pages, implementação do padrão MVC,
                                ambiente de servlets, funcionalidades do container, view facilities, JSP com
                                custom tags, controller facilities, opções para o model, aplicações web
                                assíncronas e segurança de aplicações web.
                                """),
                        "Academia de Java/Rumos"),
                education(EducationCategory.PROGRAMMING, 2012, null,
                        "SL-275-SE6 Java Programming Language, Java SE 6",
                        text("""
                                Programação orientada a objectos, identificadores, palavras-chave e tipos,
                                expressões e controlo de fluxo, arrays, desenho de classes, funcionalidades
                                avançadas de classes, exceções e assertions, collections e generics, I/O de
                                consola e de ficheiros, Swing, eventos, threads e networking.
                                """),
                        "Academia de Java/Rumos"),
                education(EducationCategory.PROGRAMMING, 2012, null,
                        "SL-110-SE6 - Fundamentals of the Java Programming Language, Java SE 6",
                        text("""
                                Tecnologia Java, análise de problemas e desenho de soluções, desenvolvimento e
                                teste de programas, variáveis, criação e utilização de objectos, operadores,
                                estruturas de decisão e de repetição, métodos, encapsulamento e construtores,
                                arrays e herança.
                                """),
                        "Academia de Java/Rumos"),
                education(EducationCategory.SPORT, 2012, null,
                        "Curso Básico de Socorrismo",
                        "Competências ao nível dos primeiros socorros.",
                        "AMI"),
                education(EducationCategory.PROGRAMMING, 2011, null,
                        "Curso de Programação em Java",
                        text("""
                                Introdução à programação em Java, entrada e saída de dados, programação
                                orientada a objectos, Applets para a web, grafismo multimédia e movimento,
                                interactividade, interface gráfico e acesso a bases de dados.
                                """),
                        "Alta Lógica Instituto de Formação Profissional, Lda."),
                education(EducationCategory.SPORT, 2010, null,
                        "Acção de Formação – Quadros interactivos Multimédia no Ensino/Aprendizagem das Artes e Expressões",
                        "Competências ao nível da interacção com quadros interactivos e com o software ActivInspire da Promethean.",
                        "Centro de Formação de Escolas dos Concelhos do Barreiro e Moita"),
                education(EducationCategory.SPORT, 2009, null,
                        "Acção de Formação – A Dança nos Programas Nacionais de Educação Física: Danças Tradicionais Portuguesas",
                        "Danças Tradicionais Portuguesas – Nível Introdutório.",
                        "Centro de Formação de Associações de Escolas da Zona Oriental do Concelho de Loures"),
                education(EducationCategory.SPORT, 2007, null,
                        "Curso de Monitores de Desporto Aventura",
                        text("""
                                Arbitragem de jogos de paintball e procedimentos necessários para a prática desta
                                actividade. Técnicas de manobras de cordas simples para rappel, escalada, slide,
                                pontes de cordas e simulação de salto com pára-quedas.
                                """),
                        "Parque Aventura Sniper"),
                education(EducationCategory.UNIVERSITY, 2013, null,
                        "Licenciatura em Engenharia Informática (Frequência)",
                        text("""
                                Introdução à Programação, Laboratórios de Programação, Desenvolvimento Centrado
                                em Objectos, Algoritmos e Estruturas de Dados, Sistemas de Informação e Bases de
                                Dados, Princípios de Programação, Redes de Computadores, Introdução aos Sistemas
                                Computacionais, Lógica de Primeira Ordem, Introdução à Investigação Operacional,
                                Física A, Introdução às Probabilidades e Estatística e Interfaces Pessoa-Máquina.
                                """),
                        "Faculdade de Ciências da Universidade de Lisboa"),
                education(EducationCategory.UNIVERSITY, 2006, null,
                        "Pós-graduação – Envelhecimento: Actividade Física e Autonomia Funcional",
                        text("""
                                Programas de exercício: treino da força, do equilíbrio, treino aquático e treino
                                aeróbio. Avaliação da função neuromuscular, função cardio-respiratória,
                                locomoção, comportamento postural, aptidão funcional e morfológica do idoso.
                                Concepção de programas de exercício e alterações da função neuromuscular e
                                osteoarticular.
                                """),
                        "Faculdade de Motricidade Humana da Universidade Técnica de Lisboa"),
                educationWithEnd(EducationCategory.UNIVERSITY, 2000, 2005,
                        "Licenciatura em Ciências do Desporto e Educação Física",
                        text("""
                                Anatomia I e II, Fisiologia geral I, geral II e do exercício, estudos práticos de
                                futebol, andebol, basquetebol, rugby, atletismo, ginástica de aparelhos e de solo,
                                natação I e II, canoagem, recreação I, II e III, métodos quantitativos I e II,
                                controlo motor e aprendizagem, observação e análise pedagógica, ensino integrado
                                e estágio pedagógico.
                                """),
                        "Faculdade de Ciências do Desporto e Educação Física da Universidade de Coimbra")
        ));
    }

    private void seedExperience() {
        if (experienceRepository.count() > 0) {
            return;
        }
        experienceRepository.saveAll(java.util.List.of(
                experience(ExperienceCategory.TEACHING, 2012, 10, 2013, 7,
                        "Docente",
                        "Leccionar a disciplina de Educação Física do 2.º ao 4.º ano de escolaridade (1.º ciclo).",
                        "Escola N.º 2 da Bobadela (Lisboa)", null),
                experience(ExperienceCategory.SPORT, 2010, 9, 2015, 8,
                        "Professor",
                        "Lecionar aulas de natação.",
                        "Holmes Place – Dolce Vita Tejo (Amadora)", null),
                experience(ExperienceCategory.TEACHING, 2010, 9, 2011, 8,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 3 turmas do 3.º ciclo (9 horas por semana).",
                        "Escola Básica Integrada Patrício Prazeres (Lisboa)", null),
                experience(ExperienceCategory.TEACHING, 2009, 9, 2010, 8,
                        "Docente",
                        "Leccionar Educação Física / Área de Expressões a 5 turmas do secundário e cursos profissionais, e treinar a equipa de Futsal Feminino no âmbito do Desporto Escolar.",
                        "Escola Secundária da Moita (Moita)", null),
                experience(ExperienceCategory.TEACHING, 2008, 10, 2009, 9,
                        "Docente",
                        "Leccionar a disciplina de Educação Física / Área Projecto a 4 turmas do 3.º ciclo (14 horas por semana).",
                        "Escola EB 2/3 Alto do Moinho (Catujal – Loures)", null),
                experience(ExperienceCategory.TEACHING, 2008, 9, 2008, 10,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 4 turmas do 1.º ciclo (12 horas por semana).",
                        "Escola EB1 n.º 1 de Casal de Cambra", null),
                experience(ExperienceCategory.TEACHING, 2008, 9, 2008, 10,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 4 turmas do 3.º ciclo ao secundário (11 horas por semana).",
                        "Colégio D. Filipa (Amadora)", null),
                experience(ExperienceCategory.SPORT, 2008, 7, 2008, 7,
                        "Coordenador de uma equipa de animação de praia",
                        "Organização, implementação e arbitragem de torneios de futebol de praia, bitoque rugby e futebol 2x2.",
                        "C.I. Eventos, Leiriasport (Praia do Pedrogão)", "2 semanas"),
                experience(ExperienceCategory.SPORT, 2008, 7, 2008, 7,
                        "Animador/Monitor de Campos de Férias",
                        "Monitor e animador de campos de férias com actividades de desporto aventura e de carácter recreativo.",
                        "Sniper, Parque Aventura (Bucelas)", "1 semana"),
                experience(ExperienceCategory.TEACHING, 2007, 9, 2008, 6,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 4 turmas do 3.º ciclo ao secundário (10 horas por semana).",
                        "Colégio D. Filipa (Amadora)", null),
                experience(ExperienceCategory.TEACHING, 2007, 10, 2008, 6,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 4 turmas do 1.º ciclo (8 horas por semana).",
                        "Escola EB1 n.º 1 de Casal de Cambra", null),
                experience(ExperienceCategory.SPORT, 2007, 7, 2007, 7,
                        "Animador/Monitor de Campos de Férias",
                        "Monitor e animador de campos de férias com actividades de desporto aventura e de carácter recreativo.",
                        "Sniper, Parque Aventura (Bucelas)", "2 semanas"),
                experience(ExperienceCategory.SPORT, 2007, 5, 2013, 9,
                        "Monitor de Desporto Aventura",
                        "Monitorizar actividades como pontes de cordas, rappel, escalada, slide e simulação de pára-quedas, e arbitrar jogos de paintball.",
                        "Sniper, Parque Aventura (Bucelas)", "trabalho ocasional"),
                experience(ExperienceCategory.TEACHING, 2006, 10, 2007, 7,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 5 turmas do 1.º ciclo (10 horas por semana).",
                        "Escola EB1 n.º 1 de Casal de Cambra", null),
                experience(ExperienceCategory.TEACHING, 2006, 9, 2007, 7,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 5 turmas do 3.º ciclo ao secundário (12 horas por semana).",
                        "Colégio D. Filipa (Amadora)", null),
                experience(ExperienceCategory.TEACHING, 2006, 9, 2006, 10,
                        "Docente",
                        "Leccionar a disciplina de Educação Física a 4 turmas do 1.º ciclo (9 horas por semana).",
                        "Escola D. Pedro V (Linda-a-Velha)", null),
                experience(ExperienceCategory.TEACHING, 2005, 9, 2006, 7,
                        "Docente",
                        "Leccionar a disciplina de Educação Física do 1.º ao 4.º ano de escolaridade (1.º ciclo).",
                        "Centro Comunitário de Casal da Cambra – Solami (Sintra)", null),
                experience(ExperienceCategory.SPORT, 2006, 1, 2006, 3,
                        "Treinador Adjunto de Futebol 11",
                        "Assistir o treinador principal na orientação e preparação da equipa de juvenis.",
                        "Clube Desportivo dos Olivais e Moscavide (Lisboa)", null),
                experience(ExperienceCategory.TEACHING, 2004, 9, 2005, 3,
                        "Docente Estagiário",
                        "Leccionar a disciplina de Educação Física ao 9.º ano de escolaridade.",
                        "Escola Básica do 2.º e 3.º Ciclos de Anadia (Aveiro)", null),
                experience(ExperienceCategory.SPORT, 2003, 8, 2003, 8,
                        "Monitor de Colónia de Férias / Actividades Desportivas",
                        "Acompanhar e desenvolver actividades junto de um grupo de jovens durante o dia.",
                        "Equinócio (Lisboa)", "1 semana"),
                experience(ExperienceCategory.SPORT, 2003, 7, 2003, 7,
                        "Monitor de Colónia de Férias / Actividades Recreativas",
                        "Acompanhar e desenvolver actividades junto de um grupo de jovens durante vários dias consecutivos.",
                        "Junta de Freguesia de Famões (Odivelas)", "2 semanas"),
                experience(ExperienceCategory.SPORT, 2002, 7, 2002, 7,
                        "Monitor de Colónia de Férias / Actividades Recreativas",
                        "Acompanhar e desenvolver actividades junto de um grupo de jovens durante vários dias consecutivos.",
                        "Junta de Freguesia de Famões (Odivelas)", "2 semanas")
        ));
    }

    private void seedProjects() {
        if (projectRepository.count() > 0) {
            return;
        }
        projectRepository.saveAll(java.util.List.of(
                new Project("portfolio",
                        "Portfolio Pessoal",
                        "Esta aplicação: currículo, percurso e projetos num só lugar.",
                        text("""
                                A versão original nasceu em 2012 como uma aplicação JSP/Servlet para praticar
                                Java EE. Esta versão mantém a ideia e o conteúdo, mas foi reconstruída com Java 25,
                                Spring Boot 4, Spring MVC, Thymeleaf, Spring Data JPA e Maven.
                                """),
                        "🌐", "Spring Boot, Thymeleaf, JPA, Maven", 1),
                new Project("calculator",
                        "Calculadora",
                        "Calculadora web criada para explorar JSP, servlets e JavaScript.",
                        text("""
                                Um dos primeiros laboratórios de programação web: uma calculadora que recebia
                                operações do utilizador e devolvia o resultado, usada para praticar servlets,
                                JSP e manipulação do DOM.
                                """),
                        "🧮", "JSP, Servlets, JavaScript", 2),
                new Project("printer",
                        "Impressora",
                        "Simulador de impressão usado como exercício de lógica e interface.",
                        text("""
                                Exercício de lógica de programação que simulava filas e estados de impressão,
                                com uma interface simples para acompanhar os trabalhos enviados.
                                """),
                        "🖨️", "JSP, Java, CSS", 3),
                new Project("analyst",
                        "Analista",
                        "Pequeno laboratório de análise de texto e dados.",
                        text("""
                                Experiência de análise de texto e contagem de ocorrências, pensada para explorar
                                estruturas de dados, expressões regulares e apresentação de resultados.
                                """),
                        "🔎", "Java, JavaScript", 4),
                new Project("database-demo",
                        "Inserção em Base de Dados",
                        "Formulário que grava registos numa base de dados relacional.",
                        text("""
                                Exemplo de ligação de uma página web a uma base de dados relacional através de
                                JDBC. A versão atual usa Spring Data JPA e uma base de dados H2 por omissão,
                                com um perfil PostgreSQL opcional.
                                """),
                        "🗄️", "JDBC, JPA, MySQL, PostgreSQL", 5),
                new Project("euromilhoes",
                        "Gerador Euromilhões",
                        "Gerador de números e estrelas, um dos primeiros exercícios em Java.",
                        text("""
                                Exercício de Java puro com TreeSet para gerar cinco números e duas estrelas
                                únicos, aplicando coleções, ordenação e geração de números aleatórios.
                                """),
                        "⭐", "Java, Collections", 6)
        ));
    }

    private static Education education(EducationCategory category, int year, Integer endYear,
                                       String title, String description, String organisation) {
        LocalDate end = endYear == null ? null : LocalDate.of(endYear, 12, 31);
        return new Education(category, LocalDate.of(year, 1, 1), end, title, description, organisation);
    }

    private static Education educationWithEnd(EducationCategory category, int year, int endYear,
                                              String title, String description, String organisation) {
        return new Education(category, LocalDate.of(year, 1, 1), LocalDate.of(endYear, 12, 31),
                title, description, organisation);
    }

    private static Experience experience(ExperienceCategory category, int startYear, int startMonth,
                                         int endYear, int endMonth, String job, String activities,
                                         String place, String note) {
        return new Experience(category, LocalDate.of(startYear, startMonth, 1),
                LocalDate.of(endYear, endMonth, 1), job, activities, place, note);
    }

    private static String text(String value) {
        return value.strip().replaceAll("\\s+", " ");
    }
}
