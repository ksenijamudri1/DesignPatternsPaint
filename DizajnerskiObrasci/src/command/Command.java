package command;

public interface Command {
	void execute();
	void unexecute();
	String getLog();
	void setLog(String log);
}
