# Use an official Node.js runtime as a parent image
FROM node:18-alpine

# Set the working directory in the container
WORKDIR /app

# Copy the package.json and package-lock.json files to the container
COPY package*.json ./

# Install the dependencies
RUN npm ci --only=production

# Copy the rest of the application files to the container
COPY . .

# Expose the port the application runs on
EXPOSE 80

# Start the application
CMD ["npm", "run", "web"]
