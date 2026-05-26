package CreationalPattern.Prototype.Example;

public class Resume implements ResumePrototype {

	private String name;
	private String email;
	private String skills;
	private String experience;

	public Resume(String name, String email, String skills, String experience) {
		this.name = name;
		this.email = email;
		this.skills = skills;
		this.experience = experience;
	}

	public Resume(Resume other) {
		this.name = other.name;
		this.email = other.email;
		this.skills = other.skills;
		this.experience = other.experience;
	}

	@Override
	public ResumePrototype cloneResume() {
		// TODO Auto-generated method stub
		return new Resume(this);
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setSkills(String skills) {
		this.skills = skills;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	@Override
	public String toString() {
		return "Resume {" + "\n name='" + name + '\'' + ",\n email='" + email + '\'' + ",\n skills='" + skills + '\''
				+ ",\n experience='" + experience + '\'' + "\n}";
	}
}
