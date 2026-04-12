import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/department/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}

export function get(id, number) {
  return axios.get("/department/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/department/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/department/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/department/delete", {
    params: {
      id,
    },
  });
}