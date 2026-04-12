import axios from "./axios-instance";

export function login(username, password) {
  const params = new URLSearchParams();
  params.append("username", username);
  params.append("password", password);

  return axios.post("/user/login", params, {
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
    },
  });
}

export function add(data) {
  return axios.post("/user/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/user/delete", {
    params: {
      id,
    },
  });
}

export function update(data) {
  return axios.patch("/user/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function get(id, username) {
  return axios.get("/user/get", {
    params: {
      id,
      username,
    },
  });
}

export function list(page, size, keyword) {
  return axios.get("/user/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}
