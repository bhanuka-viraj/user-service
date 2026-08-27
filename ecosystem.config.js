module.exports = {
  apps: [
    {
      name: 'user-service',
      script: '/usr/bin/java',
      args: ['-jar', '-Dserver.port=8081', '/opt/app/user-service.jar'],
      instances: 1,
      autorestart: true,
      watch: false,
      max_memory_restart: '1G',
      log_date_format: 'YYYY-MM-DD HH:mm:ss Z',
      error_file: '/var/log/app/user-service-error.log',
      out_file: '/var/log/app/user-service-out.log',
      merge_logs: true,
      env: {
        SPRING_PROFILES_ACTIVE: 'prod'
      }
    }
  ]
};
