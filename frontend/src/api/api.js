import axios from "axios";

const client = axios.create({
  baseURL: "/",
  timeout: 10000,
  headers: {
    "Content-Type": "application/json"
  }
});

client.interceptors.response.use(
  (response) => response.data,
  (error) => Promise.reject(error)
);

export const get = (url, config = {}) => client.get(url, config);

export const post = (url, data = {}, config = {}) =>
  client.post(url, data, config);

export const put = (url, data = {}, config = {}) =>
  client.put(url, data, config);

export const del = (url, config = {}) => client.delete(url, config);

export default client;
