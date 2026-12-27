package org.springframework.samples.petclinic.user;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
class UserController {

	private final UserRepository userRepository;

	UserController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@GetMapping("/user.html")
	public String showUserList(@RequestParam(defaultValue = "1") int page, Model model,
			RedirectAttributes redirectAttributes) {
		Page<User> paginated = findPaginated(page);
		if (page < 1 || page > Math.max(paginated.getTotalPages(), 1)) {
			redirectAttributes.addAttribute("page", 1);
			return "redirect:/user.html";
		}
		return addPaginationModel(page, paginated, model);
	}

	private String addPaginationModel(int page, Page<User> paginated, Model model) {
		List<User> listUsers = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listUsers", listUsers);
		return "users/userList";
	}

	private Page<User> findPaginated(int page) {
		int pageSize = 5;
		int safePage = Math.max(page, 1);
		Pageable pageable = PageRequest.of(safePage - 1, pageSize);
		return userRepository.findAll(pageable);
	}

	@GetMapping("/users")
	@ResponseBody
	public Collection<User> showResourcesUserList() {
		return this.userRepository.findAll();
	}

	@GetMapping({ "/users/{id}" })
	public @ResponseBody User showUser(@PathVariable Integer id) {
		return this.userRepository.findAll()
			.stream()
			.filter(u -> Objects.equals(u.getId(), id))
			.findFirst()
			.orElse(null);
	}

}