import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/grades/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}

export function get(id, number) {
  return axios.get("/grades/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/grades/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/grades/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/grades/delete", {
    params: {
      id,
    },
  });
}
