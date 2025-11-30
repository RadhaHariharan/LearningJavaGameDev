package thinmatrix.lowPolyEngine.inputsOutputs.stateControl;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class RegisteredUsers {
	
	private final Map<State, Set<InputUser>> registeredMouseUsers = new HashMap<>();
	private final Map<State, Set<InputUser>> registeredKeyboardUsers = new HashMap<>();
	
	public void registerMouseUser(State state, InputUser user) {
		registerInputUser(state, user, registeredMouseUsers);
	}
	
	public void registerKeyboardUser(State state, InputUser user) {
		registerInputUser(state, user, registeredKeyboardUsers);
	}
	
	public void registerUser(State state, InputUser user) {
		registerInputUser(state, user, registeredMouseUsers);
		registerInputUser(state, user, registeredKeyboardUsers);
	}
	
	public void initState(State state) {
		enableMouseUsers(state, true);
		enableKeyboardUsers(state, true);
	}
	
	public void endState(State state) {
		enableMouseUsers(state, false);
		enableKeyboardUsers(state, false);
	}
	
	private void registerInputUser(State state, InputUser user, Map<State, Set<InputUser>> registeredUsers) {
		Set<InputUser> users = registeredUsers.get(state);
		if(users==null) {
			users = new HashSet<>();
			registeredUsers.put(state, users);
		}
		users.add(user);
	}
	
	private void enableMouseUsers(State state, boolean enable) {
		Set<InputUser> users = registeredMouseUsers.get(state);
		if(users==null) {
			return;
		}
		for(InputUser user : users) {
			user.enableMouseUse(enable);
		}
	}
	
	private void enableKeyboardUsers(State state, boolean enable) {
		Set<InputUser> users = registeredKeyboardUsers.get(state);
		if(users==null) {
			return;
		}
		for(InputUser user : users) {
			user.enableKeyboardUse(enable);
		}
	}

}
