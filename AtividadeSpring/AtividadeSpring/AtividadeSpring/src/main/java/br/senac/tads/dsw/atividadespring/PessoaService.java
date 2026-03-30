package br.senac.tads.dsw.atividadespring;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
@Service
public class PessoaService {

	private AtomicInteger contador = new AtomicInteger(0);

	private Map<String, Pessoa> mapPessoas = Map.ofEntries(
		Map.entry("bressani", new Pessoa(contador.incrementAndGet(),
			"Dan", "Matheus Soares Bressani",
			"Msbressani@email.com", LocalDate.parse("2003-01-09"))),
		Map.entry("Hevellyn", new Pessoa(contador.incrementAndGet(),
			"Luneth", "Hevellyn Silva Sousa",
			"ciclano@email.com", LocalDate.parse("2003-05-10"))),
		Map.entry("Maria", new Pessoa(contador.incrementAndGet(),
			"Miwa", "Maria Clara Santos Silva",
			"beltrana@email.com", LocalDate.parse("2001-02-23")))
	);

	public List<Pessoa> obterPessoas() {
		return new ArrayList<>(mapPessoas.values());
	}

	public Optional<Pessoa> obterPessoa(String username) {
		return Optional.ofNullable(mapPessoas.get(username));
	}
}
